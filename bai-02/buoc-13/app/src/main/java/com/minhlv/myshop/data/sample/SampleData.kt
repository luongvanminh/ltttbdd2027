package com.minhlv.myshop.data.sample

data class SampleProduct(
    val id: Int,
    val name: String,
    val price: Long,
    val stock: Int,
    val isNew: Boolean = false
)

val sampleProducts = listOf(
    SampleProduct(1, "Áo khoác Nike nam", 1_250_000, 12, isNew = true),
    SampleProduct(2, "Áo thun Adidas nữ", 350_000, 0),
    SampleProduct(3, "Giày chạy bộ Puma nữ", 1_890_000, 5)
)

val sampleCategories = listOf("Áo thun", "Áo khoác", "Giày thể thao", "Đồ tập", "Phụ kiện")
