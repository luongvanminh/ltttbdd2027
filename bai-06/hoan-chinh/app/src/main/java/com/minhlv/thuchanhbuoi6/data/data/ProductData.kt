package com.minhlv.thuchanhbuoi6.data.data

import android.content.Context
import com.minhlv.thuchanhbuoi6.data.model.ProductModel
import com.minhlv.thuchanhbuoi6.data.model.ProductResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

class ReadData(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadData(): List<ProductModel> = withContext(Dispatchers.IO) {
        val text = context.assets.open("files/productlist.json")
            .bufferedReader()
            .use { it.readText() }
        json.decodeFromString<ProductResponse>(text).data
    }
}
