package com.minhlv.wishlist

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.File

class WishlistStore(private val context: Context) {
    private val json = Json { prettyPrint = true; ignoreUnknownKeys = true }
    private val file get() = File(context.filesDir, "wishlist.json")

    suspend fun load(): List<Item> = withContext(Dispatchers.IO) {
        try {
            val text = if (file.exists()) {
                file.readText()                       // dữ liệu của người dùng
            } else {
                context.assets.open("seed.json")      // dữ liệu mẫu
                    .bufferedReader().use { it.readText() }
            }
            json.decodeFromString<List<Item>>(text)
        } catch (e: Exception) {
            emptyList()                               // file hỏng: bắt đầu lại
        }
    }

    suspend fun save(items: List<Item>) = withContext(Dispatchers.IO) {
        val tmp = File(context.filesDir, "wishlist.json.tmp")
        tmp.writeText(json.encodeToString(items))     // ghi file tạm trước
        tmp.renameTo(file)                            // rồi đổi tên: không mất dữ liệu nếu app bị tắt giữa chừng
    }
}
