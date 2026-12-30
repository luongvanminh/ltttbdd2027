package com.minhlv.thuchanhbuoi7.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ProductModel(
    val id: Int? = null,
    val name: String = "",
    val price: Int = 0,
    val img: String = "",
    val desc: String = "",
    val catId: Int = 0
)
