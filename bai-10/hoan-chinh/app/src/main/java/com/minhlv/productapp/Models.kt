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

// Danh sách của DummyJSON nằm trong khóa products
@Serializable
data class DummyList(val products: List<DummyProduct>, val total: Int = 0)

@Serializable
data class DummyProduct(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val thumbnail: String = ""
)

@Serializable
data class DummyBody(
    val title: String,
    val description: String,
    val price: Double,
    val thumbnail: String
)

fun DummyProduct.toProduct() =
    Product(id.toString(), title, price, description, thumbnail)

fun ProductBody.toDummy() =
    DummyBody(title = name, description = description, price = price, thumbnail = image)
