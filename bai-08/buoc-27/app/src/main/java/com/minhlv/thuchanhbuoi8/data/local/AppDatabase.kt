package com.minhlv.thuchanhbuoi8.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.minhlv.thuchanhbuoi8.data.local.dao.CategoryDao
import com.minhlv.thuchanhbuoi8.data.local.dao.ProductDao
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import com.minhlv.thuchanhbuoi8.data.model.ProductModel

@Database(
    entities = [CategoryModel::class, ProductModel::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
}
