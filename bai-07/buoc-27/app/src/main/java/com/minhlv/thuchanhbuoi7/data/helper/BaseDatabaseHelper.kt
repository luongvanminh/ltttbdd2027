package com.minhlv.thuchanhbuoi7.data.helper

import com.minhlv.thuchanhbuoi7.data.model.CategoryModel
import com.minhlv.thuchanhbuoi7.data.model.ProductModel

interface BaseDatabaseHelper {
    suspend fun insertCategory(category: CategoryModel)
    suspend fun categories(): List<CategoryModel>
    suspend fun category(id: Int): CategoryModel?
    suspend fun updateCategory(category: CategoryModel)
    suspend fun deleteCategory(id: Int)

    suspend fun insertProduct(product: ProductModel)
    suspend fun products(): List<ProductModel>
    suspend fun product(id: Int): ProductModel?
    suspend fun updateProduct(product: ProductModel)
    suspend fun deleteProduct(id: Int)
}
