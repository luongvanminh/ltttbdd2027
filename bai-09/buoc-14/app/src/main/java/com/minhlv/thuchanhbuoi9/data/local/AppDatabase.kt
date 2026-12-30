package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.minhlv.thuchanhbuoi9.data.local.dao.UserDao

@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
