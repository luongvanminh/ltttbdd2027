package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.minhlv.thuchanhbuoi9.data.local.dao.CartDao
import com.minhlv.thuchanhbuoi9.data.local.dao.CategoryDao
import com.minhlv.thuchanhbuoi9.data.local.dao.OrderDao
import com.minhlv.thuchanhbuoi9.data.local.dao.ProductDao
import com.minhlv.thuchanhbuoi9.data.local.dao.RatingDao
import com.minhlv.thuchanhbuoi9.data.local.dao.UserDao
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.OrderItemModel
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.ProductImageModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel

@Database(
    entities = [
        UserEntity::class,
        CategoryModel::class,
        ProductModel::class,
        ProductImageModel::class,
        CartEntity::class,
        RatingEntity::class,
        OrderModel::class,
        OrderItemModel::class
    ],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun ratingDao(): RatingDao
    abstract fun orderDao(): OrderDao
}
