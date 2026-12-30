import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.util.Collections
import kotlin.time.Duration.Companion.seconds

@Serializable
data class Push(val id: Long, val title: String, val body: String)

@Serializable
data class SendRequest(val title: String, val body: String)

object Hub {
    private var nextId = 1L
    private val history = mutableListOf<Push>()        // các tin đã gửi, để gửi bù
    val sessions: MutableSet<DefaultWebSocketServerSession> =
        Collections.synchronizedSet(mutableSetOf())    // các điện thoại đang nối

    @Synchronized
    fun create(title: String, body: String): Push {
        val p = Push(nextId++, title, body)
        history += p
        return p
    }

    @Synchronized
    fun after(id: Long): List<Push> = history.filter { it.id > id }
}

val apiKey: String = System.getenv("PUSH_KEY") ?: "dev-key"

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        install(WebSockets) { pingPeriod = 15.seconds }
        install(ContentNegotiation) { json() }
        routing {
            webSocket("/ws") {
                val last = call.request.queryParameters["last"]?.toLongOrNull() ?: 0L
                Hub.after(last).forEach { send(Frame.Text(Json.encodeToString(it))) }
                Hub.sessions += this
                try {
                    for (frame in incoming) { }        // giữ kết nối mở
                } finally {
                    Hub.sessions -= this
                }
            }
            post("/send") {
                if (call.request.headers["X-Api-Key"] != apiKey) {
                    call.respond(HttpStatusCode.Unauthorized)
                    return@post
                }
                val req = call.receive<SendRequest>()
                if (req.title.length > 80 || req.body.length > 300) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@post
                }
                val push = Hub.create(req.title, req.body)
                val text = Json.encodeToString(push)
                Hub.sessions.toList().forEach { it.send(Frame.Text(text)) }
                call.respondText("sent to ${Hub.sessions.size} phone(s)")
            }
        }
    }.start(wait = true)
}
