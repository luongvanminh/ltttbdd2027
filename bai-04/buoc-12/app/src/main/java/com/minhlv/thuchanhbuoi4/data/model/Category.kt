package com.minhlv.thuchanhbuoi4.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: Int? = null,
    val name: String? = null,
    val img: String? = null
)

// Đối tượng gốc của file JSON: { "data": [ ... ] }
@Serializable
data class CategoryResponse(
    val data: List<Category>
)
