package com.minhlv.thuchanhbuoi8.data.helper

import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import kotlinx.coroutines.flow.Flow

interface BaseDatabaseHelper {
    suspend fun insertCategory(category: CategoryModel)
    fun categories(): Flow<List<CategoryModel>>
    suspend fun category(id: Int): CategoryModel?
    suspend fun updateCategory(category: CategoryModel)
    suspend fun deleteCategory(id: Int)
}
