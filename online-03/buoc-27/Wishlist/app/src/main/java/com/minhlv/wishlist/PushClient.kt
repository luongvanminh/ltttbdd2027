package com.minhlv.wishlist

import android.content.SharedPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import java.util.concurrent.TimeUnit

@Serializable
data class Push(val id: Long, val title: String, val body: String)

class PushClient(
    private val prefs: SharedPreferences,
    private val onPush: (Push) -> Unit
) {
    private val http = OkHttpClient.Builder().pingInterval(20, TimeUnit.SECONDS).build()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var socket: WebSocket? = null
    private var retry = 0
    private var closed = false

    fun connect() {
        closed = false
        val last = prefs.getLong("lastPushId", 0L)     // tin cuối cùng đã nhận
        val req = Request.Builder().url("ws://${Config.SERVER}/ws?last=$last").build()
        socket = http.newWebSocket(req, listener)
    }

    fun close() {
        closed = true
        socket?.close(1000, "bye")
        scope.cancel()
    }

    private fun reconnect() {
        if (closed) return
        val wait = minOf(30_000L, 1_000L shl retry.coerceAtMost(5))  // 1s, 2s, 4s ... 30s
        retry++
        scope.launch { delay(wait); if (!closed) connect() }
    }

    private val listener = object : WebSocketListener() {
        override fun onOpen(webSocket: WebSocket, response: Response) { retry = 0 }
        override fun onMessage(webSocket: WebSocket, text: String) {
            val push = Json.decodeFromString<Push>(text)
            prefs.edit().putLong("lastPushId", push.id).apply()
            onPush(push)
        }
        override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) = reconnect()
        override fun onClosed(webSocket: WebSocket, code: Int, reason: String) = reconnect()
    }
}
