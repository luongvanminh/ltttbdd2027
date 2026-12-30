package com.minhlv.thuchanhbuoi9.admin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import kotlinx.coroutines.launch

// Các thao tác thay đổi sản phẩm: chỉ khu quản trị dùng
class AdminProductViewModel : ViewModel() {
    private val database = DatabaseService.instance

    fun save(product: ProductModel) {
        viewModelScope.launch {
            if (product.id == null) {
                database.insertProduct(product)
            } else {
                database.updateProduct(product)
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            database.deleteProduct(id)
        }
    }
}
