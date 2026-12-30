package com.minhlv.thuchanhbuoi7.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi7.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi7.data.model.ProductModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val database = DatabaseService.instance

    private val _products = MutableStateFlow<List<ProductModel>?>(null)
    val products: StateFlow<List<ProductModel>?> = _products.asStateFlow()

    init {
        viewModelScope.launch { reload() }
    }

    private suspend fun reload() {
        _products.value = database.products()
    }

    fun save(product: ProductModel) {
        viewModelScope.launch {
            if (product.id == null) {
                database.insertProduct(product)
            } else {
                database.updateProduct(product)
            }
            reload()
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            database.deleteProduct(id)
            reload()
        }
    }
}
