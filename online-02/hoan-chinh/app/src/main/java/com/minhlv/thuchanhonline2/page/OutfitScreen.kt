package com.minhlv.thuchanhonline2.page

import android.content.ClipData
import android.content.ClipDescription
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.draganddrop.dragAndDropSource
import androidx.compose.foundation.draganddrop.dragAndDropTarget
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draganddrop.DragAndDropEvent
import androidx.compose.ui.draganddrop.DragAndDropTarget
import androidx.compose.ui.draganddrop.DragAndDropTransferData
import androidx.compose.ui.draganddrop.mimeTypes
import androidx.compose.ui.draganddrop.toAndroidDragEvent
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhonline2.R

private val allItems = listOf("Áo thun xanh", "Áo khoác đỏ", "Quần short", "Giày trắng", "Ba lô")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OutfitScreen(onBack: () -> Unit) {
    // Chỉ nhớ món đã chọn, phần còn lại tính ra được
    var chosen by rememberSaveable { mutableStateOf(listOf<String>()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Phối đồ") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DropBox(
                title = "Tủ đồ",
                items = allItems - chosen.toSet(),
                onDropItem = { chosen = chosen - it },
                onTapItem = { chosen = chosen + it }
            )
            DropBox(
                title = "Bộ đồ hôm nay",
                items = chosen,
                // Trừ trước rồi cộng, để thả lại vào chính ô này không bị lặp
                onDropItem = { chosen = chosen - it + it },
                onTapItem = { chosen = chosen - it }
            )
        }
    }
}

// Một ô nhận đồ: viền đậm lên khi có món đang ở phía trên
@Composable
private fun ColumnScope.DropBox(
    title: String,
    items: List<String>,
    onDropItem: (String) -> Unit,
    onTapItem: (String) -> Unit
) {
    var isOver by remember { mutableStateOf(false) }
    val currentOnDrop by rememberUpdatedState(onDropItem)
    val target = remember {
        object : DragAndDropTarget {
            override fun onEntered(event: DragAndDropEvent) { isOver = true }
            override fun onExited(event: DragAndDropEvent) { isOver = false }
            override fun onEnded(event: DragAndDropEvent) { isOver = false }
            override fun onDrop(event: DragAndDropEvent): Boolean {
                val text = event.toAndroidDragEvent().clipData.getItemAt(0).text.toString()
                // Chữ kéo từ ứng dụng khác sang thì không nhận
                if (text !in allItems) return false
                currentOnDrop(text)
                return true
            }
        }
    }
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .border(
                width = if (isOver) 3.dp else 1.dp,
                color = if (isOver) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                shape = shape
            )
            .dragAndDropTarget(
                shouldStartDragAndDrop = { event ->
                    event.mimeTypes().contains(ClipDescription.MIMETYPE_TEXT_PLAIN)
                },
                target = target
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items.forEach { item ->
                Text(
                    text = item,
                    modifier = Modifier
                        // Nhấn giữ rồi kéo: gói tên món vào ClipData để gửi đi
                        .dragAndDropSource { _ ->
                            DragAndDropTransferData(ClipData.newPlainText("item", item))
                        }
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        // Cách thay thế: chạm để chuyển sang ô kia
                        .clickable { onTapItem(item) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
            }
        }
    }
}
