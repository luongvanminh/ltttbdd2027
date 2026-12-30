package com.minhlv.thuchanhbuoi7.data.helper

import com.minhlv.thuchanhbuoi7.data.model.CategoryModel

interface BaseDatabaseHelper {
    suspend fun insertCategory(category: CategoryModel)
    suspend fun categories(): List<CategoryModel>
    suspend fun category(id: Int): CategoryModel?
    suspend fun updateCategory(category: CategoryModel)
    suspend fun deleteCategory(id: Int)
}
