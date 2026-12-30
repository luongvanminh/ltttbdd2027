package com.minhlv.thuchanhbuoi8.data.model

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "category")
data class CategoryModel(
    @PrimaryKey(autoGenerate = true) val id: Int? = null,
    val name: String,
    val desc: String
)
