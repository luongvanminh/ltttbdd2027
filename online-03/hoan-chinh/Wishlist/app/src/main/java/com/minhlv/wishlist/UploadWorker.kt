package com.minhlv.wishlist

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

class UploadWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val store = EventStore(applicationContext)
        val batch = store.oldest(50)                   // mỗi lô nhiều nhất 50 sự kiện
        if (batch.isEmpty()) return@withContext Result.success()
        try {
            val body = eventJson.encodeToString(batch).toRequestBody("application/json".toMediaType())
            val req = Request.Builder().url("http://${Config.SERVER}/events").post(body).build()
            OkHttpClient().newCall(req).execute().use { res ->
                if (!res.isSuccessful) return@withContext Result.retry()
            }
            store.remove(batch.map { it.id }.toSet())  // chỉ xóa sau khi server nhận
            Result.success()
        } catch (e: IOException) {
            Result.retry()                             // không có mạng: để lần sau
        }
    }
}
