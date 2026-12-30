@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.SquareAndPencil
import io.github.robinpcrd.cupertino.icons.outlined.Trash
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemBlue
import io.github.robinpcrd.cupertino.theme.systemRed
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

private val ActionWidth = 72.dp     // độ rộng mỗi nút lộ ra khi vuốt

// Dòng danh sách vuốt sang trái để hiện nút Xóa (và Sửa nếu có onEdit).
// Các nút trượt vào từ mép phải, cao bằng dòng; biểu tượng giữ nguyên kích thước.
@Composable
fun SwipeRevealItem(
    isOpen: Boolean,
    onOpenChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
    onEdit: (() -> Unit)? = null,       // null: dòng chỉ có nút Xóa
    content: @Composable () -> Unit
) {
    // Tổng độ rộng các nút, đổi từ dp sang pixel
    val actionCount = if (onEdit == null) 1 else 2
    val actionsPx = with(LocalDensity.current) { (ActionWidth * actionCount).toPx() }
    // Vị trí ngang của dòng: 0 là đóng, -actionsPx là mở hết
    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()

    // Khi trạng thái mở/đóng thay đổi thì trượt đến vị trí tương ứng
    LaunchedEffect(isOpen) {
        offsetX.animateTo(if (isOpen) -actionsPx else 0f, tween(250))
    }

    // Bắt sự kiện kéo ngang: dòng đi theo ngón tay
    val dragState = rememberDraggableState { delta ->
        scope.launch {
            offsetX.snapTo((offsetX.value + delta).coerceIn(-actionsPx, 0f))
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(CupertinoTheme.shapes.medium)     // cắt phần nằm ngoài dòng
    ) {
        // Nội dung của dòng
        Box(
            modifier = Modifier
                .offset { IntOffset(offsetX.value.roundToInt(), 0) }
                .draggable(
                    state = dragState,
                    orientation = Orientation.Horizontal,
                    onDragStopped = { velocity ->
                        // Vuốt nhanh thì theo hướng vuốt, vuốt chậm thì xét đã quá nửa chưa
                        val open = when {
                            velocity < -800f -> true
                            velocity > 800f -> false
                            else -> offsetX.value < -actionsPx / 2
                        }
                        if (open != isOpen) {
                            onOpenChange(open)
                        } else {
                            offsetX.animateTo(if (open) -actionsPx else 0f, tween(250))
                        }
                    }
                )
        ) {
            content()
        }
        // Các nút đặt ngoài mép phải, trượt vào cùng lúc với nội dung
        Box(
            modifier = Modifier.matchParentSize(),      // cao bằng dòng
            contentAlignment = Alignment.CenterEnd
        ) {
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .offset { IntOffset((actionsPx + offsetX.value).roundToInt(), 0) }
            ) {
                if (onEdit != null) {
                    SwipeAction(
                        CupertinoIcons.Outlined.SquareAndPencil, "Edit",
                        CupertinoColors.systemBlue, onEdit
                    )
                }
                SwipeAction(
                    CupertinoIcons.Outlined.Trash, "Delete",
                    CupertinoColors.systemRed, onDelete
                )
            }
        }
    }
}

// Một nút hành động: nền cao bằng dòng, biểu tượng ở giữa với kích thước cố định
@Composable
private fun SwipeAction(
    icon: ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .width(ActionWidth)
            .fillMaxHeight()
            .background(color)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        CupertinoIcon(
            icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp),        // không thay đổi khi trượt
            tint = Color.White
        )
    }
}
