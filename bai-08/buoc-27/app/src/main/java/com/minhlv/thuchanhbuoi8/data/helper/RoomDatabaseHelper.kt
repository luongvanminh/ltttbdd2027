package com.minhlv.thuchanhbuoi8.data.helper

import com.minhlv.thuchanhbuoi8.data.local.AppDatabase
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import kotlinx.coroutines.flow.Flow

class RoomDatabaseHelper(database: AppDatabase) : BaseDatabaseHelper {
    private val categoryDao = database.categoryDao()
    private val productDao = database.productDao()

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

    // Product
    override suspend fun insertProduct(product: ProductModel) {
        productDao.insert(product)
    }

    override fun products(): Flow<List<ProductModel>> = productDao.getAll()

    override suspend fun product(id: Int): ProductModel? = productDao.getById(id)

    override suspend fun updateProduct(product: ProductModel) {
        productDao.update(product)
    }

    override suspend fun deleteProduct(id: Int) {
        productDao.deleteById(id)
    }
}
