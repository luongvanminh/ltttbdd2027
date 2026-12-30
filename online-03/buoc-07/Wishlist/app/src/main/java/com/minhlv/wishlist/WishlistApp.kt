package com.minhlv.wishlist

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun WishlistApp(vm: WishlistViewModel = viewModel()) {
    val items by vm.items.collectAsState()
    var showForm by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Item?>(null) }

    BackHandler(enabled = showForm) { showForm = false }   // nút Back đóng biểu mẫu

    if (showForm) {
        ItemForm(
            initial = editing,
            onSave = { name, price, note ->
                val old = editing
                vm.upsert(
                    Item(
                        id = old?.id ?: vm.nextId(),
                        name = name, price = price, note = note,
                        bought = old?.bought ?: false
                    )
                )
                showForm = false
            },
            onCancel = { showForm = false }
        )
    } else {
        WishlistScreen(
            items = items,
            onAdd = { editing = null; showForm = true },
            onEdit = { editing = it; showForm = true },
            onToggle = vm::toggleBought,
            onDelete = vm::delete
        )
    }
}
