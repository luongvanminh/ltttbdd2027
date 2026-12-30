package com.minhlv.thuchanhbuoi8.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Insert
    suspend fun insert(category: CategoryModel)

    // Flow phát danh sách mới mỗi khi bảng thay đổi
    @Query("SELECT * FROM category")
    fun getAll(): Flow<List<CategoryModel>>

    @Query("SELECT * FROM category WHERE id = :id")
    suspend fun getById(id: Int): CategoryModel?

    @Update
    suspend fun update(category: CategoryModel)

    @Query("DELETE FROM category WHERE id = :id")
    suspend fun deleteById(id: Int)
}
