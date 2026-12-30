package com.minhlv.thuchanhbuoi9.data.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.minhlv.thuchanhbuoi9.data.local.UserEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Đơn hàng đã đặt (bảng orders). Thông tin giao hàng được chép lại
// tại thời điểm mua, sau này đổi hồ sơ cũng không ảnh hưởng đơn cũ.
@Entity(
    tableName = "orders",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("userId")]
)
data class OrderModel(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val createdAt: Long,
    val receiverName: String,
    val phone: String,
    val address: String,
    val payment: String,
    val shipping: String,
    val shippingFee: Int,
    val subtotal: Int,
    val deletedByUser: Boolean = false      // xóa mềm: người dùng đã xóa
) {
    val total: Int get() = subtotal + shippingFee
}

// Đổi mili giây thành chuỗi ngày giờ theo múi giờ của máy
fun formatDateTime(millis: Long): String =
    SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.US).format(Date(millis))
