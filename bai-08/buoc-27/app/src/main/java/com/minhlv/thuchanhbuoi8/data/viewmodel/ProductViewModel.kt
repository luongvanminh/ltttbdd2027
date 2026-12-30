package com.minhlv.thuchanhbuoi8.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi8.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // null: đang tải
    val products: StateFlow<List<ProductModel>?> = database.products()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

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
