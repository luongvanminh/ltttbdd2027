package com.minhlv.wishlist

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@Composable
fun ItemCard(
    item: Item,
    onToggle: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(Modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = item.bought, onCheckedChange = { onToggle() })
            Column(Modifier.weight(1f)) {
                Text(
                    item.name,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (item.bought) TextDecoration.LineThrough else null
                )
                Text("%,.0f đ".format(item.price))
                if (item.note.isNotBlank()) {
                    Text(item.note, style = MaterialTheme.typography.bodySmall)
                }
            }
            IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, "Sửa") }
            IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, "Xóa") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishlistScreen(
    items: List<Item>,
    onAdd: () -> Unit,
    onEdit: (Item) -> Unit,
    onToggle: (Item) -> Unit,
    onDelete: (Item) -> Unit
) {
    var hideBought by remember { mutableStateOf(false) }
    val shown = if (hideBought) items.filter { !it.bought } else items

    val context = LocalContext.current
    val settings = remember { Settings(context) }
    var showSettings by remember { mutableStateOf(false) }
    var push by remember { mutableStateOf(settings.pushEnabled) }
    var track by remember { mutableStateOf(settings.trackingAllowed) }
    val tracker = (context.applicationContext as MyApp).tracker

    if (showSettings) {
        AlertDialog(
            onDismissRequest = { showSettings = false },
            confirmButton = { TextButton({ showSettings = false }) { Text("Xong") } },
            title = { Text("Cài đặt") },
            text = {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Nhận thông báo từ cửa hàng", Modifier.weight(1f))
                        Switch(checked = push, onCheckedChange = { on ->
                            push = on
                            settings.pushEnabled = on
                            val i = Intent(context, PushService::class.java)
                            if (on) ContextCompat.startForegroundService(context, i)
                            else context.stopService(i)
                        })
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Chia sẻ thống kê ẩn danh")
                            Text(
                                "Chỉ đếm lượt dùng, không gửi nội dung bạn nhập",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(checked = track, onCheckedChange = { on ->
                            track = on
                            tracker.setAllowed(on)
                        })
                    }
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Wishlist") },
                actions = {
                    IconButton({ showSettings = true }) { Icon(Icons.Default.Settings, "Cài đặt") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, "Thêm") }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(horizontal = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Ẩn món đã mua", Modifier.weight(1f))
                Switch(checked = hideBought, onCheckedChange = { hideBought = it })
            }
            Text("Tổng: %,.0f đ".format(shown.sumOf { it.price }))
            Spacer(Modifier.height(8.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(shown, key = { it.id }) { item ->
                    ItemCard(item, { onToggle(item) }, { onEdit(item) }, { onDelete(item) })
                }
            }
        }
    }
}
