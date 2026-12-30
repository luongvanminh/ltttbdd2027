package com.minhlv.thuchanhbuoi8.data.helper

import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.data.model.UserModel
import kotlinx.coroutines.flow.Flow

interface BaseDatabaseHelper {
    suspend fun insertCategory(category: CategoryModel)
    fun categories(): Flow<List<CategoryModel>>
    suspend fun category(id: Int): CategoryModel?
    suspend fun updateCategory(category: CategoryModel)
    suspend fun deleteCategory(id: Int)

    suspend fun insertProduct(product: ProductModel)
    fun products(): Flow<List<ProductModel>>
    suspend fun product(id: Int): ProductModel?
    suspend fun updateProduct(product: ProductModel)
    suspend fun deleteProduct(id: Int)

    suspend fun register(username: String, password: String): UserModel?  // null: tên đã có
    suspend fun login(username: String, password: String): UserModel?     // null: sai thông tin
}
