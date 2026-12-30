package com.minhlv.thuchanhbuoi9.data.helper

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.minhlv.thuchanhbuoi9.data.local.AppDatabase
import com.minhlv.thuchanhbuoi9.data.local.MIGRATION_1_2
import com.minhlv.thuchanhbuoi9.data.local.MIGRATION_2_3
import com.minhlv.thuchanhbuoi9.data.local.MIGRATION_3_4
import com.minhlv.thuchanhbuoi9.data.local.MIGRATION_4_5

object DatabaseService {
    lateinit var instance: BaseDatabaseHelper
        private set

    // @Synchronized: MainActivity và Worker có thể gọi cùng lúc
    @Synchronized
    fun init(context: Context) {
        if (!::instance.isInitialized) {
            val database = Room.databaseBuilder<AppDatabase>(
                context.applicationContext,
                "db_product_room.db"
            )
                .setDriver(AndroidSQLiteDriver())   // dùng SQLite có sẵn của Android
                .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                .build()
            instance = RoomDatabaseHelper(database)
        }
    }
}
