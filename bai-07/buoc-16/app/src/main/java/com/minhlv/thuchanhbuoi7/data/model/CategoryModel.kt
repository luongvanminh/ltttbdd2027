package com.minhlv.thuchanhbuoi7.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CategoryModel(
    val id: Int? = null,
    val name: String,
    val desc: String
)
