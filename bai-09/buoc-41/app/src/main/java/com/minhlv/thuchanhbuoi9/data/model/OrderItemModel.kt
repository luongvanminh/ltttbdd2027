package com.minhlv.thuchanhbuoi9.data.model

import androidx.room3.Entity
import androidx.room3.ForeignKey

// Một sản phẩm trong đơn hàng (bảng order_items). Tên và giá được chép lại,
// không tạo khóa ngoại đến product để admin xóa sản phẩm vẫn còn lịch sử mua.
@Entity(
    tableName = "order_items",
    primaryKeys = ["orderId", "productId"],
    foreignKeys = [
        ForeignKey(
            entity = OrderModel::class,
            parentColumns = ["id"],
            childColumns = ["orderId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class OrderItemModel(
    val orderId: Int,
    val productId: Int,
    val productName: String,
    val price: Int,
    val quantity: Int
) {
    val subtotal: Int get() = price * quantity
}
