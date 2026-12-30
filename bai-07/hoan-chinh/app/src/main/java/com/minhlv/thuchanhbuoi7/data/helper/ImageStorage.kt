package com.minhlv.thuchanhbuoi7.data.helper

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.IOException
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object ImageStorage {
    // Trả về đường dẫn file đã chép; null nếu không đọc được ảnh
    suspend fun save(context: Context, uri: Uri): String? = withContext(Dispatchers.IO) {
        val folder = File(context.filesDir, "product_images").apply { mkdirs() }
        val file = File(folder, "${UUID.randomUUID()}.img")
        try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                file.outputStream().use { output -> input.copyTo(output) }
                file.absolutePath
            }
        } catch (e: IOException) {
            file.delete()
            null
        }
    }
}
