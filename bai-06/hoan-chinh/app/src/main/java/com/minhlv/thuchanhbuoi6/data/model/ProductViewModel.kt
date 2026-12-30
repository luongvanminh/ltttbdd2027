package com.minhlv.thuchanhbuoi6.data.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProductViewModel : ViewModel() {
    // Chỉ ViewModel được sửa _cart, giao diện chỉ được đọc cart
    private val _cart = MutableStateFlow<List<ProductModel>>(emptyList())
    val cart: StateFlow<List<ProductModel>> = _cart.asStateFlow()

    fun addToCart(product: ProductModel) {
        _cart.update { current -> current + product }          // tạo danh sách mới
    }

    fun removeFromCart(index: Int) {
        _cart.update { current ->
            current.filterIndexed { i, _ -> i != index }
        }
    }
}
