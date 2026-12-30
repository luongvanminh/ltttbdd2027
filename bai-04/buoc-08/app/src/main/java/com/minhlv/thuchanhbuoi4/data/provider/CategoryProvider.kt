package com.minhlv.thuchanhbuoi4.data.provider

import android.content.Context
import com.minhlv.thuchanhbuoi4.data.model.Category
import com.minhlv.thuchanhbuoi4.data.model.CategoryResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

class CategoryProvider(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadData(): List<Category> = withContext(Dispatchers.IO) {
        val text = context.assets.open("files/categorylist.json")
            .bufferedReader()
            .use { it.readText() }
        json.decodeFromString<CategoryResponse>(text).data
    }
}
