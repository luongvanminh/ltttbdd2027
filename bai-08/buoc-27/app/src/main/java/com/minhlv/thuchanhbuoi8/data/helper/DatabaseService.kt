package com.minhlv.thuchanhbuoi8.data.helper

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.minhlv.thuchanhbuoi8.data.local.AppDatabase
import com.minhlv.thuchanhbuoi8.data.local.MIGRATION_1_2

object DatabaseService {
    lateinit var instance: BaseDatabaseHelper
        private set

    fun init(context: Context) {
        if (!::instance.isInitialized) {
            val database = Room.databaseBuilder<AppDatabase>(
                context.applicationContext,
                "db_product_room.db"
            )
                .setDriver(AndroidSQLiteDriver())   // dùng SQLite có sẵn của Android
                .addMigrations(MIGRATION_1_2)
                .build()
            instance = RoomDatabaseHelper(database)
        }
    }
}
