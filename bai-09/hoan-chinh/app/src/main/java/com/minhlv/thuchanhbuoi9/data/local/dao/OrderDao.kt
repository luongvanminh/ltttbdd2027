package com.minhlv.thuchanhbuoi9.data.local.dao

import androidx.room3.Dao
import androidx.room3.Query
import com.minhlv.thuchanhbuoi9.data.model.OrderItemModel
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    // Đơn của một người, bỏ qua đơn họ đã xóa; đơn mới nhất đứng đầu
    @Query("SELECT * FROM orders WHERE userId = :userId AND deletedByUser = 0 ORDER BY createdAt DESC")
    fun userOrders(userId: Int): Flow<List<OrderModel>>

    @Query("SELECT * FROM orders WHERE id = :id")
    suspend fun find(id: Int): OrderModel?

    @Query("SELECT * FROM order_items WHERE orderId = :orderId")
    suspend fun items(orderId: Int): List<OrderItemModel>

    // Xóa mềm: chỉ đánh dấu, dữ liệu vẫn còn. Trả về số dòng được cập nhật
    @Query(
        "UPDATE orders SET deletedByUser = 1 " +
            "WHERE id = :id AND userId = :userId AND deletedByUser = 0"
    )
    suspend fun softDelete(id: Int, userId: Int): Int
}
