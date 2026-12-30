package com.minhlv.thuchanhbuoi4.data.provider

import android.content.Context
import com.minhlv.thuchanhbuoi4.data.model.Product
import com.minhlv.thuchanhbuoi4.data.model.ProductResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

class ProductProvider(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadData(): List<Product> = withContext(Dispatchers.IO) {
        val text = context.assets.open("files/productlist.json")
            .bufferedReader()
            .use { it.readText() }
        json.decodeFromString<ProductResponse>(text).data
    }
}
