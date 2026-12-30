package com.minhlv.thuchanhbuoi9.admin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import kotlinx.coroutines.launch

// Các thao tác thay đổi danh mục: chỉ khu quản trị dùng
class AdminCategoryViewModel : ViewModel() {
    private val database = DatabaseService.instance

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
