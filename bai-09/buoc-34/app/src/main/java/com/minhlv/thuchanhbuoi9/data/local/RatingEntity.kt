package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import com.minhlv.thuchanhbuoi9.data.model.ProductModel

// Mỗi người dùng đánh giá mỗi sản phẩm một lần (1 đến 5 sao), chọn lại thì ghi đè
@Entity(
    tableName = "ratings",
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
data class RatingEntity(
    val userId: Int,
    val productId: Int,
    val stars: Int
)
