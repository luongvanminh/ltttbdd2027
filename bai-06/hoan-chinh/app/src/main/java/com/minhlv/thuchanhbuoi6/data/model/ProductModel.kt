package com.minhlv.thuchanhbuoi6.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ProductModel(
    val id: Int? = null,
    val name: String? = null,
    val price: Int? = null,
    val img: String? = null,
    val desc: String? = null,
    val catId: Int? = null
)

@Serializable
data class ProductResponse(val data: List<ProductModel>)
