package com.minhlv.wishlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WishlistViewModel(app: Application) : AndroidViewModel(app) {
    private val store = WishlistStore(app)
    private val _items = MutableStateFlow<List<Item>>(emptyList())
    val items: StateFlow<List<Item>> = _items

    init {
        viewModelScope.launch { _items.value = store.load() }
    }

    fun nextId(): Long = (_items.value.maxOfOrNull { it.id } ?: 0L) + 1

    fun upsert(item: Item) {              // thêm mới hoặc cập nhật theo id
        val list = _items.value
        _items.value =
            if (list.any { it.id == item.id }) list.map { if (it.id == item.id) item else it }
            else list + item
        persist()
    }

    fun toggleBought(item: Item) = upsert(item.copy(bought = !item.bought))

    fun delete(item: Item) {
        _items.value = _items.value - item
        persist()
    }

    private fun persist() {
        val snapshot = _items.value       // chụp danh sách tại thời điểm này
        viewModelScope.launch { store.save(snapshot) }
    }
}
