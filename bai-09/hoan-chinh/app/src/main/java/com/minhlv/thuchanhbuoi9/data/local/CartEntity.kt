package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import com.minhlv.thuchanhbuoi9.data.model.ProductModel

// Một dòng trong giỏ hàng: người dùng nào, sản phẩm nào, số lượng bao nhiêu
@Entity(
    tableName = "cart_items",
    primaryKeys = ["userId", "productId"],
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ProductModel::class,
            parentColumns = ["id"],
            childColumns = ["productId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("productId")]
)
data class CartEntity(
    val userId: Int,
    val productId: Int,
    val quantity: Int
)
