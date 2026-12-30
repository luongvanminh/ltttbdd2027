package com.minhlv.wishlist

import kotlinx.serialization.Serializable

@Serializable
data class Item(
    val id: Long,
    val name: String,
    val price: Double,
    val note: String = "",
    val bought: Boolean = false
)
