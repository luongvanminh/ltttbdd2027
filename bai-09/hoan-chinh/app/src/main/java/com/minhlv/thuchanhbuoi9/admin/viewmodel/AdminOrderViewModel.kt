package com.minhlv.thuchanhbuoi9.admin.viewmodel

import androidx.lifecycle.ViewModel
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.model.OrderWithItems

// Admin xem được đơn hàng của mọi người dùng
class AdminOrderViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // Trả về null nếu adminId không phải tài khoản admin
    suspend fun order(orderId: Int, adminId: Int): OrderWithItems? =
        database.orderForAdmin(orderId, adminId)
}
