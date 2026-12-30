package com.minhlv.thuchanhbuoi9.data.local.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert
import com.minhlv.thuchanhbuoi9.data.local.RatingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RatingDao {
    @Query("SELECT * FROM ratings WHERE productId = :productId")
    fun forProduct(productId: Int): Flow<List<RatingEntity>>

    @Upsert
    suspend fun upsert(rating: RatingEntity)
}
