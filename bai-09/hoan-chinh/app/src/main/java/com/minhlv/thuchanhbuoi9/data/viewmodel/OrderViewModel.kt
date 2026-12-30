package com.minhlv.thuchanhbuoi9.data.viewmodel

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.helper.SessionManager
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.OrderWithItems
import com.minhlv.thuchanhbuoi9.notification.Notifier
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OrderViewModel(private val userId: Int) : ViewModel() {
    private val database = DatabaseService.instance

    // Chỉ gồm đơn của người này và chưa bị xóa; null: đang tải
    val orders: StateFlow<List<OrderModel>?> = database.userOrders(userId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    suspend fun order(orderId: Int): OrderWithItems? =
        database.orderForUser(orderId, userId)

    // Xóa mềm: đơn hàng vẫn còn trong database
    fun delete(orderId: Int) {
        viewModelScope.launch {
            if (database.hideOrder(orderId, userId)) {
                Notifier.cancelOrderPlaced(orderId)     // hủy thông báo đang hẹn
                Notifier.orderDeleted(orderId)
            }
        }
    }
}

// Mỗi tài khoản dùng một OrderViewModel riêng
@Composable
fun rememberOrderViewModel(): OrderViewModel {
    val userId = SessionManager.currentUserId() ?: 0
    return viewModel(key = "order_$userId") { OrderViewModel(userId) }
}
