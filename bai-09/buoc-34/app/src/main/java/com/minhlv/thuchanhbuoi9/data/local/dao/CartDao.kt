package com.minhlv.thuchanhbuoi9.data.local.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Upsert
import com.minhlv.thuchanhbuoi9.data.local.CartEntity
import com.minhlv.thuchanhbuoi9.data.model.CartLine
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query(
        "SELECT product.*, cart_items.quantity AS quantity FROM cart_items " +
            "INNER JOIN product ON product.id = cart_items.productId " +
            "WHERE cart_items.userId = :userId"
    )
    fun lines(userId: Int): Flow<List<CartLine>>

    @Query("SELECT * FROM cart_items WHERE userId = :userId")
    suspend fun items(userId: Int): List<CartEntity>

    @Query("SELECT quantity FROM cart_items WHERE userId = :userId AND productId = :productId")
    suspend fun quantity(userId: Int, productId: Int): Int?

    @Query("SELECT stock FROM product WHERE id = :productId")
    suspend fun stock(productId: Int): Int?

    // Thêm mới, nếu đã có (trùng khóa chính) thì cập nhật
    @Upsert
    suspend fun upsert(item: CartEntity)

    @Query("DELETE FROM cart_items WHERE userId = :userId AND productId = :productId")
    suspend fun delete(userId: Int, productId: Int)

    @Query("DELETE FROM cart_items WHERE userId = :userId")
    suspend fun clear(userId: Int)

    // Chỉ trừ khi còn đủ hàng; trả về số dòng được cập nhật
    @Query("UPDATE product SET stock = stock - :quantity WHERE id = :productId AND stock >= :quantity")
    suspend fun decreaseStock(productId: Int, quantity: Int): Int

    // Thanh toán trong một transaction: có lỗi thì không thay đổi gì
    @Transaction
    suspend fun checkout(userId: Int) {
        val cart = items(userId)
        check(cart.isNotEmpty()) { "Cart is empty" }
        cart.forEach { item ->
            check(decreaseStock(item.productId, item.quantity) == 1) { "Not enough stock" }
        }
        clear(userId)
    }
}
