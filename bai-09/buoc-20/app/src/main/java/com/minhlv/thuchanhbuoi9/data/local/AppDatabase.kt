package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.minhlv.thuchanhbuoi9.data.local.dao.CategoryDao
import com.minhlv.thuchanhbuoi9.data.local.dao.UserDao
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel

@Database(
    entities = [UserEntity::class, CategoryModel::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
}
