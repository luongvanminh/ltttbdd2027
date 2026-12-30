package com.minhlv.thuchanhbuoi8.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert
    suspend fun insert(product: ProductModel)

    // Flow phát danh sách mới mỗi khi bảng thay đổi
    @Query("SELECT * FROM product")
    fun getAll(): Flow<List<ProductModel>>

    @Query("SELECT * FROM product WHERE id = :id")
    suspend fun getById(id: Int): ProductModel?

    @Update
    suspend fun update(product: ProductModel)

    @Query("DELETE FROM product WHERE id = :id")
    suspend fun deleteById(id: Int)
}
