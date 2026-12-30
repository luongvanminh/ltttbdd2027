package com.minhlv.thuchanhbuoi8.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi8.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // null: đang tải
    val categories: StateFlow<List<CategoryModel>?> = database.categories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun save(category: CategoryModel) {
        viewModelScope.launch {
            if (category.id == null) {
                database.insertCategory(category)
            } else {
                database.updateCategory(category)
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            database.deleteCategory(id)
        }
    }
}
