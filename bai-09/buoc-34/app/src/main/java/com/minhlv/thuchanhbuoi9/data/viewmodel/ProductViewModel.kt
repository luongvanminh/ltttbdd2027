package com.minhlv.thuchanhbuoi9.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

// Chỉ đọc dữ liệu: cả hai khu cùng dùng
class ProductViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // null: đang tải
    val products: StateFlow<List<ProductModel>?> = database.products()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    // Các hình chụp thêm của một sản phẩm
    fun images(productId: Int): Flow<List<String>> = database.productImages(productId)
}
