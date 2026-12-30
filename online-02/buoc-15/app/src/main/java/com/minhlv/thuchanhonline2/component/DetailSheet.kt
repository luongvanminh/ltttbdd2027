package com.minhlv.thuchanhonline2.component

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.animateTo
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhonline2.model.Product
import com.minhlv.thuchanhonline2.model.formatPrice
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

// Ba mức dừng của tấm trượt
enum class SheetLevel { Peek, Half, Full }

// Ở mức thấp nhất, phần ló lên cao 96dp
private val PeekHeight = 96.dp

@Composable
fun DetailSheet(product: Product, modifier: Modifier = Modifier) {
    val state = remember { AnchoredDraggableState(SheetLevel.Peek) }
    val peekPx = with(LocalDensity.current) { PeekHeight.toPx() }
    val scope = rememberCoroutineScope()
    val isOpen = state.currentValue != SheetLevel.Peek

    // Đang mở thì nút Back của máy thu tấm trượt lại, không thoát màn hình
    BackHandler(enabled = isOpen) {
        scope.launch { state.animateTo(SheetLevel.Peek) }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            // Biết chiều cao rồi mới tính được ba điểm neo
            .onSizeChanged { size ->
                val height = size.height.toFloat()
                state.updateAnchors(
                    DraggableAnchors {
                        SheetLevel.Peek at height - peekPx
                        SheetLevel.Half at height * 0.5f
                        SheetLevel.Full at height * 0.15f
                    }
                )
            }
    ) {
        // Lớp mờ đậm dần theo vị trí của tấm trượt
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (isOpen) {
                        Modifier.pointerInput(Unit) {
                            detectTapGestures {
                                scope.launch { state.animateTo(SheetLevel.Peek) }
                            }
                        }
                    } else {
                        Modifier
                    }
                )
        ) {
            val lowest = size.height - peekPx
            val highest = size.height * 0.15f
            val progress = (lowest - state.requireOffset()) / (lowest - highest)
            drawRect(Color.Black, alpha = 0.5f * progress.coerceIn(0f, 1f))
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f)
                .offset { IntOffset(x = 0, y = state.requireOffset().roundToInt()) }
                .anchoredDraggable(state, Orientation.Vertical),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Thanh nắm
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .size(width = 40.dp, height = 4.dp)
                        .background(MaterialTheme.colorScheme.outline, CircleShape)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = formatPrice(product.price),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )
                    // Cách thay thế cho thao tác kéo
                    TextButton(onClick = {
                        scope.launch {
                            state.animateTo(if (isOpen) SheetLevel.Peek else SheetLevel.Half)
                        }
                    }) {
                        Text(if (isOpen) "Thu gọn" else "Chi tiết")
                    }
                }
                Text(product.name, style = MaterialTheme.typography.titleMedium)
                Text(product.desc)
                Text("Đổi trả trong 7 ngày. Giao hàng toàn quốc.")
            }
        }
    }
}
