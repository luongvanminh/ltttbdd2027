package com.minhlv.thuchanhonline2.component

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.unit.dp

// Đặt hai ngón rồi vuốt lên ít nhất 80dp thì gọi onSwipeUp một lần
@Composable
fun Modifier.twoFingerSwipeUp(onSwipeUp: () -> Unit): Modifier {
    val currentOnSwipeUp by rememberUpdatedState(onSwipeUp)
    return pointerInput(Unit) {
        val distance = 80.dp.toPx()
        awaitEachGesture {
            awaitFirstDown(requireUnconsumed = false)
            var moved = 0f
            var done = false
            do {
                // Initial: nhận sự kiện trước danh sách nằm bên trong
                val event = awaitPointerEvent(PointerEventPass.Initial)
                val fingers = event.changes.filter { it.pressed }
                if (fingers.size == 2) {
                    // Quãng đường trung bình của hai ngón, vuốt lên là số âm
                    moved += (fingers[0].positionChange().y + fingers[1].positionChange().y) / 2
                    // Báo là đã dùng, để danh sách không cuộn theo
                    fingers.forEach { it.consume() }
                    if (!done && moved < -distance) {
                        done = true
                        currentOnSwipeUp()
                    }
                }
            } while (fingers.isNotEmpty())
        }
    }
}
