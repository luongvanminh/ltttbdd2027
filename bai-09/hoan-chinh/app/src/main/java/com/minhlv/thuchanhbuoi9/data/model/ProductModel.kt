package com.minhlv.thuchanhbuoi9.data.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "product",
    foreignKeys = [
        ForeignKey(
            entity = CategoryModel::class,
            parentColumns = ["id"],
            childColumns = ["catId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("catId")]
)
data class ProductModel(
    @PrimaryKey(autoGenerate = true) val id: Int? = null,
    val name: String = "",
    val price: Int = 0,
    val img: String = "",
    val desc: String = "",
    val catId: Int = 0,
    val stock: Int = 0          // số lượng hàng tồn kho
)
