package com.minhlv.thuchanhonline2.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Mọi thứ màn hình cần để vẽ, gom vào một lớp
data class ShopUiState(
    val products: List<Product> = sampleProducts,
    val likedIds: Set<Int> = emptySet(),
    val isRefreshing: Boolean = false
)

class ShopViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()

    // Sản phẩm vừa xóa và vị trí cũ của nó, để hoàn tác
    private var lastRemoved: Pair<Int, Product>? = null

    // Nhấn đúp: chỉ thích, không bỏ thích
    fun like(id: Int) = _uiState.update { it.copy(likedIds = it.likedIds + id) }

    // Nút hình tim: đang thích thì bỏ, chưa thích thì thêm
    fun toggleLike(id: Int) = _uiState.update {
        it.copy(likedIds = if (id in it.likedIds) it.likedIds - id else it.likedIds + id)
    }

    fun remove(id: Int) {
        val products = _uiState.value.products
        val index = products.indexOfFirst { it.id == id }
        if (index == -1) return
        lastRemoved = index to products[index]
        _uiState.update { state ->
            state.copy(products = state.products.filter { it.id != id })
        }
    }

    // Đặt sản phẩm vừa xóa về đúng vị trí cũ
    fun undoRemove() {
        val (index, product) = lastRemoved ?: return
        lastRemoved = null
        _uiState.update { state ->
            val products = state.products.toMutableList()
            products.add(index.coerceAtMost(products.size), product)
            state.copy(products = products)
        }
    }

    // Giả lập tải lại từ mạng: chờ 1,2 giây rồi lấy lại danh sách đầy đủ
    fun refresh() {
        if (_uiState.value.isRefreshing) return
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true) }
            delay(1200)
            lastRemoved = null
            _uiState.update { it.copy(products = sampleProducts, isRefreshing = false) }
        }
    }
}
