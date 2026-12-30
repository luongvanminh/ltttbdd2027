package com.minhlv.thuchanhbuoi7.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi7.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi7.data.model.CategoryModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // null: đang tải
    private val _categories = MutableStateFlow<List<CategoryModel>?>(null)
    val categories: StateFlow<List<CategoryModel>?> = _categories.asStateFlow()

    init {
        viewModelScope.launch { reload() }
    }

    private suspend fun reload() {
        _categories.value = database.categories()
    }

    fun save(category: CategoryModel) {
        viewModelScope.launch {
            if (category.id == null) {
                database.insertCategory(category)
            } else {
                database.updateCategory(category)
            }
            reload()
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            database.deleteCategory(id)
            reload()
        }
    }
}
