package com.minhlv.thuchanhbuoi9.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.local.RatingEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class RatingViewModel : ViewModel() {
    private val database = DatabaseService.instance

    fun ratings(productId: Int): Flow<List<RatingEntity>> = database.ratings(productId)

    fun rate(userId: Int, productId: Int, stars: Int) {
        viewModelScope.launch {
            database.rate(userId, productId, stars)
        }
    }
}
