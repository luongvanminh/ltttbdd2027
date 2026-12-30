package com.minhlv.thuchanhbuoi9.data.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey

// Hình chụp thêm của một sản phẩm. Hình chính vẫn nằm ở cột img của bảng product
@Entity(
    tableName = "product_images",
    foreignKeys = [
        ForeignKey(
            entity = ProductModel::class,
            parentColumns = ["id"],
            childColumns = ["productId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("productId")]
)
data class ProductImageModel(
    @PrimaryKey(autoGenerate = true) val id: Int? = null,
    val productId: Int = 0,
    val img: String = "",
    val position: Int = 0       // thứ tự hiển thị
)
