package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.async.executeSQL

// Phiên bản 1 -> 2: thêm bảng category
val MIGRATION_1_2 = object : Migration(1, 2) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `category` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT,
                `name` TEXT NOT NULL,
                `desc` TEXT NOT NULL
            )
            """.trimIndent()
        )
    }
}

// Phiên bản 2 -> 3: thêm bảng product và product_images
val MIGRATION_2_3 = object : Migration(2, 3) {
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
                `stock` INTEGER NOT NULL,
                FOREIGN KEY(`catId`) REFERENCES `category`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE INDEX IF NOT EXISTS `index_product_catId` ON `product` (`catId`)"
        )
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `product_images` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT,
                `productId` INTEGER NOT NULL,
                `img` TEXT NOT NULL,
                `position` INTEGER NOT NULL,
                FOREIGN KEY(`productId`) REFERENCES `product`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE INDEX IF NOT EXISTS `index_product_images_productId` " +
                "ON `product_images` (`productId`)"
        )
    }
}

// Phiên bản 3 -> 4: thêm bảng giỏ hàng và bảng đánh giá
val MIGRATION_3_4 = object : Migration(3, 4) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `cart_items` (
                `userId` INTEGER NOT NULL,
                `productId` INTEGER NOT NULL,
                `quantity` INTEGER NOT NULL,
                PRIMARY KEY(`userId`, `productId`),
                FOREIGN KEY(`userId`) REFERENCES `users`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE,
                FOREIGN KEY(`productId`) REFERENCES `product`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE INDEX IF NOT EXISTS `index_cart_items_productId` ON `cart_items` (`productId`)"
        )
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `ratings` (
                `userId` INTEGER NOT NULL,
                `productId` INTEGER NOT NULL,
                `stars` INTEGER NOT NULL,
                PRIMARY KEY(`userId`, `productId`),
                FOREIGN KEY(`userId`) REFERENCES `users`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE,
                FOREIGN KEY(`productId`) REFERENCES `product`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE INDEX IF NOT EXISTS `index_ratings_productId` ON `ratings` (`productId`)"
        )
    }
}

// Phiên bản 4 -> 5: thêm bảng đơn hàng và sản phẩm trong đơn
val MIGRATION_4_5 = object : Migration(4, 5) {
    override suspend fun migrate(connection: SQLiteConnection) {
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `orders` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `userId` INTEGER NOT NULL,
                `createdAt` INTEGER NOT NULL,
                `receiverName` TEXT NOT NULL,
                `phone` TEXT NOT NULL,
                `address` TEXT NOT NULL,
                `payment` TEXT NOT NULL,
                `shipping` TEXT NOT NULL,
                `shippingFee` INTEGER NOT NULL,
                `subtotal` INTEGER NOT NULL,
                `deletedByUser` INTEGER NOT NULL,
                FOREIGN KEY(`userId`) REFERENCES `users`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        connection.executeSQL(
            "CREATE INDEX IF NOT EXISTS `index_orders_userId` ON `orders` (`userId`)"
        )
        connection.executeSQL(
            """
            CREATE TABLE IF NOT EXISTS `order_items` (
                `orderId` INTEGER NOT NULL,
                `productId` INTEGER NOT NULL,
                `productName` TEXT NOT NULL,
                `price` INTEGER NOT NULL,
                `quantity` INTEGER NOT NULL,
                PRIMARY KEY(`orderId`, `productId`),
                FOREIGN KEY(`orderId`) REFERENCES `orders`(`id`)
                    ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
    }
}
