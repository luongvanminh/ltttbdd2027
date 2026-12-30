package com.minhlv.thuchanhbuoi9.data.viewmodel

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.helper.SessionManager
import com.minhlv.thuchanhbuoi9.data.model.CartLine
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.notification.Notifier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(private val userId: Int) : ViewModel() {
    private val database = DatabaseService.instance

    // null: đang tải
    val lines: StateFlow<List<CartLine>?> = database.cartLines(userId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    // Thông báo ngắn sau khi thêm vào giỏ
    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun add(product: ProductModel, quantity: Int = 1) {
        val productId = product.id ?: return
        viewModelScope.launch {
            val added = database.addToCart(userId, productId, quantity)
            _message.value = if (added) {
                "Added $quantity × ${product.name} to cart"
            } else {
                "Cannot add: only ${product.stock} in stock"
            }
        }
    }

    fun setQuantity(productId: Int, quantity: Int) {
        viewModelScope.launch {
            database.setCartQuantity(userId, productId, quantity)
        }
    }

    fun remove(productId: Int) {
        viewModelScope.launch {
            database.removeFromCart(userId, productId)
        }
    }

    fun checkout(order: OrderModel, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = database.checkout(order)
            if (result != null) {
                // Sau 1 phút hiện thông báo chi tiết đơn hàng
                Notifier.scheduleOrderPlaced(result.orderId, userId)
                // Báo ngay những sản phẩm vừa được mua hết
                result.soldOut.forEach { Notifier.soldOut(it) }
            }
            onResult(result != null)
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}

// Mỗi tài khoản dùng một CartViewModel riêng (phân biệt bằng key)
@Composable
fun rememberCartViewModel(): CartViewModel {
    val userId = SessionManager.currentUserId() ?: 0
    return viewModel(key = "cart_$userId") { CartViewModel(userId) }
}
