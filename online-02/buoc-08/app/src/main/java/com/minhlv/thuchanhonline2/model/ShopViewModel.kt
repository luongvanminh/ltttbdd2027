package com.minhlv.thuchanhonline2.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Mọi thứ màn hình cần để vẽ, gom vào một lớp
data class ShopUiState(
    val products: List<Product> = sampleProducts,
    val likedIds: Set<Int> = emptySet()
)

class ShopViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()

    // Nhấn đúp: chỉ thích, không bỏ thích
    fun like(id: Int) = _uiState.update { it.copy(likedIds = it.likedIds + id) }

    // Nút hình tim: đang thích thì bỏ, chưa thích thì thêm
    fun toggleLike(id: Int) = _uiState.update {
        it.copy(likedIds = if (id in it.likedIds) it.likedIds - id else it.likedIds + id)
    }
}
