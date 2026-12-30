package com.minhlv.thuchanhbuoi8.data.local

import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.async.executeSQL

// Phiên bản 1 -> 2: thêm bảng product
val MIGRATION_1_2 = object : Migration(1, 2) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `product` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT,
                `name` TEXT NOT NULL,
                `price` INTEGER NOT NULL,
                `img` TEXT NOT NULL,
                `desc` TEXT NOT NULL,
                `catId` INTEGER NOT NULL,
                FOREIGN KEY(`catId`) REFERENCES `category`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE INDEX IF NOT EXISTS `index_product_catId` ON `product` (`catId`)"
        )
    }
}

// Phiên bản 2 -> 3: thêm bảng users
val MIGRATION_2_3 = object : Migration(2, 3) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `users` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `username` TEXT NOT NULL COLLATE NOCASE,
                `password_hash` TEXT NOT NULL,
                `salt` TEXT NOT NULL
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE UNIQUE INDEX IF NOT EXISTS `index_users_username` ON `users` (`username`)"
        )
    }
}
