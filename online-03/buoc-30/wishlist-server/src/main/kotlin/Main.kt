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
import java.sql.Connection
import java.sql.DriverManager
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

@Serializable
data class EventDto(
    val id: String,
    val name: String,
    val param: String? = null,
    val time: Long,
    val installId: String
)

val db: Connection = DriverManager.getConnection("jdbc:sqlite:track.db").also {
    it.createStatement().execute(
        """CREATE TABLE IF NOT EXISTS events(
           id TEXT PRIMARY KEY, name TEXT, param TEXT,
           time INTEGER, installId TEXT)"""
    )
}

fun esc(s: String) = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")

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
            post("/events") {
                val list = call.receive<List<EventDto>>()
                if (list.size > 200) {                 // giới hạn kích thước lô
                    call.respond(HttpStatusCode.BadRequest)
                    return@post
                }
                synchronized(db) {
                    val st = db.prepareStatement("INSERT OR IGNORE INTO events VALUES (?,?,?,?,?)")
                    for (e in list) {
                        st.setString(1, e.id.take(64))
                        st.setString(2, e.name.take(40))
                        st.setString(3, e.param?.take(100))
                        st.setLong(4, e.time)
                        st.setString(5, e.installId.take(64))
                        st.addBatch()
                    }
                    st.executeBatch()
                }
                call.respondText("ok")
            }
            get("/stats") {
                val rows = StringBuilder()
                synchronized(db) {
                    db.createStatement().executeQuery(
                        """SELECT name, COUNT(*) AS n, COUNT(DISTINCT installId) AS users
                           FROM events GROUP BY name ORDER BY n DESC"""
                    ).use { rs ->
                        while (rs.next()) {
                            rows.append("<tr><td>${esc(rs.getString("name"))}</td>" +
                                "<td>${rs.getInt("n")}</td><td>${rs.getInt("users")}</td></tr>")
                        }
                    }
                }
                call.respondText(
                    "<h1>Events</h1><table border=1>" +
                        "<tr><th>Event</th><th>Count</th><th>Users</th></tr>$rows</table>",
                    ContentType.Text.Html
                )
            }
        }
    }.start(wait = true)
}
