package com.minhlv.thuchanhbuoi8.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.minhlv.thuchanhbuoi8.data.local.dao.CategoryDao
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel

@Database(
    entities = [CategoryModel::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
}
