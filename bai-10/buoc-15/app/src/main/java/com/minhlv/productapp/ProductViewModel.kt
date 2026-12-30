package com.minhlv.productapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

sealed interface UiState {
    data object Loading : UiState
    data class Success(val items: List<Product>) : UiState
    data class Error(val message: String) : UiState
}

class ProductViewModel(
    private val repo: ProductRepository = MockApiRepository()
) : ViewModel() {

    var state by mutableStateOf<UiState>(UiState.Loading)
        private set

    init { load() }

    fun load() {
        state = UiState.Loading
        viewModelScope.launch {
            state = repo.load().fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(describe(it)) }
            )
        }
    }
}
