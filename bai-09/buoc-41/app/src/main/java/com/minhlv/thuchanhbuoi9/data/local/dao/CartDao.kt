package com.minhlv.thuchanhbuoi9.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Upsert
import com.minhlv.thuchanhbuoi9.data.local.CartEntity
import com.minhlv.thuchanhbuoi9.data.model.CartLine
import com.minhlv.thuchanhbuoi9.data.model.CheckoutResult
import com.minhlv.thuchanhbuoi9.data.model.OrderItemModel
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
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

    @Query("SELECT * FROM product WHERE id = :productId")
    suspend fun product(productId: Int): ProductModel?

    @Insert
    suspend fun insertOrder(order: OrderModel): Long

    @Insert
    suspend fun insertOrderItems(items: List<OrderItemModel>)

    // Thanh toán trong một transaction: có lỗi thì không thay đổi gì
    @Transaction
    suspend fun checkout(info: OrderModel): CheckoutResult {
        val cart = items(info.userId)
        check(cart.isNotEmpty()) { "Cart is empty" }
        val soldOut = mutableListOf<ProductModel>()
        val lines = cart.map { item ->
            check(decreaseStock(item.productId, item.quantity) == 1) { "Not enough stock" }
            val product = checkNotNull(product(item.productId))
            if (product.stock == 0) soldOut.add(product)
            // Giá lấy từ database tại thời điểm mua
            OrderItemModel(0, item.productId, product.name, product.price, item.quantity)
        }
        val order = info.copy(subtotal = lines.sumOf { it.subtotal })
        val orderId = insertOrder(order).toInt()
        insertOrderItems(lines.map { it.copy(orderId = orderId) })
        clear(info.userId)
        return CheckoutResult(orderId, soldOut)
    }
}
