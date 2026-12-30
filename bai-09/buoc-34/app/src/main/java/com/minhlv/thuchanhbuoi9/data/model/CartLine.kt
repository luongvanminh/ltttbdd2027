package com.minhlv.thuchanhbuoi9.data.model

import androidx.room3.Embedded

// Sản phẩm trong giỏ hàng kèm số lượng đã chọn
data class CartLine(
    @Embedded val product: ProductModel,
    val quantity: Int
) {
    val subtotal: Int get() = product.price * quantity
}
