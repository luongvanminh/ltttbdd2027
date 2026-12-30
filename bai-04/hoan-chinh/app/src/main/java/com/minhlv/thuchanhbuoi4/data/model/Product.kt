package com.minhlv.thuchanhbuoi4.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int? = null,
    val name: String? = null,
    val price: Int? = null,
    val img: String? = null,
    val des: String? = null
)

@Serializable
data class ProductResponse(
    val data: List<Product>
)
