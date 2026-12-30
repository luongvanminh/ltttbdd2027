package com.minhlv.productapp

import kotlinx.serialization.Serializable

// Dữ liệu nhận về từ máy chủ
@Serializable
data class Product(
    val id: String,
    val name: String = "",
    val price: Double = 0.0,
    val description: String = "",
    val image: String = ""
)

// Dữ liệu gửi đi khi thêm hoặc sửa, không có id
@Serializable
data class ProductBody(
    val name: String,
    val price: Double,
    val description: String,
    val image: String
)
