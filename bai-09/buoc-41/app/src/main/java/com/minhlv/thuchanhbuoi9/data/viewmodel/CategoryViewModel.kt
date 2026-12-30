package com.minhlv.thuchanhbuoi9.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

// Chỉ đọc dữ liệu: cả hai khu cùng dùng
class CategoryViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // null: đang tải
    val categories: StateFlow<List<CategoryModel>?> = database.categories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
