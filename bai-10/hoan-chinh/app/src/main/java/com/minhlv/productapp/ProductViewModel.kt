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
    private val repo: ProductRepository = DummyJsonRepository()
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

    // Lời nhắn ngắn cho người dùng, hiện bằng Snackbar
    var message by mutableStateOf<String?>(null)
        private set
    fun consumeMessage() { message = null }

    // Sửa danh sách đang hiển thị, chỉ khi đang ở trạng thái Success
    private fun change(f: (List<Product>) -> List<Product>) {
        (state as? UiState.Success)?.let { state = UiState.Success(f(it.items)) }
    }

    fun add(body: ProductBody) = viewModelScope.launch {
        repo.create(body).fold(
            onSuccess = { created ->
                change { it + created }
                message = "Đã thêm ${created.name}"
            },
            onFailure = { message = describe(it) }
        )
    }

    fun edit(id: String, body: ProductBody) = viewModelScope.launch {
        repo.update(id, body).fold(
            onSuccess = { saved ->
                change { list -> list.map { if (it.id == id) saved else it } }
                message = "Đã cập nhật"
            },
            onFailure = { message = describe(it) }
        )
    }

    fun remove(id: String) = viewModelScope.launch {
        repo.delete(id).fold(
            onSuccess = {
                change { list -> list.filterNot { it.id == id } }
                message = "Đã xóa"
            },
            onFailure = { message = describe(it) }
        )
    }
}
