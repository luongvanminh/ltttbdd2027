package com.minhlv.shopui.data

import androidx.compose.ui.graphics.Color

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    val rating: Float,
    val color: Color
)

val categories = listOf("Shoes", "T-shirts", "Shorts", "Jackets", "Bags")

private val brands = listOf("Nike", "Adidas", "Puma")

private val palette = listOf(
    Color(0xFF3F51B5), Color(0xFF009688), Color(0xFFE91E63),
    Color(0xFFFF9800), Color(0xFF795548)
)

val sampleProducts: List<Product> = List(40) { i ->
    Product(
        id = i,
        name = "${brands[i % brands.size]} ${i + 1}",
        price = 9.99 + i * 7,
        category = categories[i % categories.size],
        rating = 3f + (i % 5) * 0.4f,
        color = palette[i % palette.size]
    )
}
