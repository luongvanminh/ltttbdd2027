package com.minhlv.thuchanhbuoi8.data.helper

import com.minhlv.thuchanhbuoi8.data.local.AppDatabase
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import kotlinx.coroutines.flow.Flow

class RoomDatabaseHelper(database: AppDatabase) : BaseDatabaseHelper {
    private val categoryDao = database.categoryDao()

    // Category
    override suspend fun insertCategory(category: CategoryModel) {
        categoryDao.insert(category)
    }

    override fun categories(): Flow<List<CategoryModel>> = categoryDao.getAll()

    override suspend fun category(id: Int): CategoryModel? = categoryDao.getById(id)

    override suspend fun updateCategory(category: CategoryModel) {
        categoryDao.update(category)
    }

    override suspend fun deleteCategory(id: Int) {
        categoryDao.deleteById(id)
    }
}
