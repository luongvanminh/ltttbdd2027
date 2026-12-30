package com.minhlv.wishlist

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun WishlistApp(vm: WishlistViewModel = viewModel()) {
    val items by vm.items.collectAsState()
    var showForm by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Item?>(null) }
    val tracker = (LocalContext.current.applicationContext as MyApp).tracker

    LaunchedEffect(showForm) {                            // chạy lại mỗi khi đổi màn hình
        tracker.log("screen_view", if (showForm) "form" else "list")
    }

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
                tracker.log(if (old == null) "add_item" else "edit_item")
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
            onDelete = { tracker.log("delete_item"); vm.delete(it) }
        )
    }
}
