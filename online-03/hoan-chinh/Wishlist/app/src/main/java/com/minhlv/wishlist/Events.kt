package com.minhlv.wishlist

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.util.UUID

@Serializable
data class Event(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val param: String? = null,
    val time: Long = System.currentTimeMillis(),
    val installId: String
)

val eventJson = Json { encodeDefaults = true }          // gửi cả các ô có giá trị mặc định

class EventStore(private val context: Context) {
    private val file get() = File(context.filesDir, "events.json")

    private companion object {
        val lock = Mutex()                             // một khóa chung cho mọi EventStore
    }

    private fun read(): List<Event> = try {
        if (file.exists()) eventJson.decodeFromString(file.readText()) else emptyList()
    } catch (e: Exception) { emptyList() }

    private fun write(list: List<Event>) = file.writeText(eventJson.encodeToString(list))

    suspend fun add(e: Event) = lock.withLock { withContext(Dispatchers.IO) { write(read() + e) } }
    suspend fun oldest(n: Int) = lock.withLock { withContext(Dispatchers.IO) { read().take(n) } }
    suspend fun remove(ids: Set<String>) =
        lock.withLock { withContext(Dispatchers.IO) { write(read().filter { it.id !in ids }) } }
    suspend fun clear() =
        lock.withLock { withContext(Dispatchers.IO) { file.delete() } }
}

class Tracker(context: Context) {
    private val settings = Settings(context)
    private val store = EventStore(context)
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun log(name: String, param: String? = null) {
        if (!settings.trackingAllowed) return          // chưa đồng ý: không ghi gì
        scope.launch { store.add(Event(name = name, param = param, installId = settings.installId)) }
    }

    fun setAllowed(on: Boolean) {
        settings.trackingAllowed = on
        if (!on) scope.launch { store.clear() }        // tắt: xóa sự kiện đang chờ gửi
    }
}
