package com.minhlv.thuchanhonline2.component

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animate
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.minhlv.thuchanhonline2.R
import kotlinx.coroutines.launch

private const val MAX_SCALE = 4f

@Composable
fun ZoomImage(
    @DrawableRes image: Int,
    description: String,
    modifier: Modifier = Modifier
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var rotation by remember { mutableFloatStateOf(0f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var boxSize by remember { mutableStateOf(IntSize.Zero) }

    // Hình phóng to bao nhiêu thì được kéo lệch bấy nhiêu, không cho trôi mất
    fun limit(value: Offset, atScale: Float): Offset {
        val maxX = boxSize.width * (atScale - 1) / 2
        val maxY = boxSize.height * (atScale - 1) / 2
        return Offset(value.x.coerceIn(-maxX, maxX), value.y.coerceIn(-maxY, maxY))
    }

    // Hai ngón: chụm mở và xoay. Kéo: di chuyển hình đang phóng to
    val transformState = rememberTransformableState { centroid, zoomChange, panChange, rotationChange ->
        val newScale = (scale * zoomChange).coerceIn(1f, MAX_SCALE)
        // centroid là điểm giữa các ngón, đổi sang tính từ tâm khung
        val fingers = centroid - Offset(boxSize.width / 2f, boxSize.height / 2f)
        // Phóng quanh chỗ đặt ngón tay, rồi cộng thêm quãng kéo
        offset = limit(fingers + (offset - fingers) * (newScale / scale) + panChange, newScale)
        scale = newScale
        rotation += rotationChange
    }
    val scope = rememberCoroutineScope()

    // Chuyển dần tới mức mới. Người dùng chạm hai ngón vào giữa chừng thì tự dừng
    fun animateTo(newScale: Float, newRotation: Float) = scope.launch {
        transformState.transform {
            val oldScale = scale
            val oldRotation = rotation
            val oldOffset = offset
            val newOffset = limit(oldOffset, newScale)
            animate(initialValue = 0f, targetValue = 1f) { progress, _ ->
                scale = lerp(oldScale, newScale, progress)
                rotation = lerp(oldRotation, newRotation, progress)
                offset = lerp(oldOffset, newOffset, progress)
            }
        }
    }

    fun reset() = animateTo(newScale = 1f, newRotation = 0f)

    Box(
        modifier = modifier
            .fillMaxSize()
            .clipToBounds()
            .onSizeChanged { boxSize = it }
            .pointerInput(Unit) {
                detectTapGestures(
                    onDoubleTap = {
                        // Đang phóng hoặc xoay thì về ban đầu, ngược lại thì phóng gấp đôi
                        if (scale > 1f || rotation != 0f) reset() else animateTo(2f, 0f)
                    }
                )
            }
            .transformable(transformState)
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = description,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    rotationZ = rotation
                    translationX = offset.x
                    translationY = offset.y
                }
        )
        // Bốn nút làm được mọi việc của cử chỉ hai ngón
        Row(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
        ) {
            ZoomButton(R.drawable.ic_zoom_out, "Thu nhỏ") {
                animateTo((scale / 1.5f).coerceAtLeast(1f), rotation)
            }
            ZoomButton(R.drawable.ic_zoom_in, "Phóng to") {
                animateTo((scale * 1.5f).coerceAtMost(MAX_SCALE), rotation)
            }
            ZoomButton(R.drawable.ic_rotate_right, "Xoay phải") {
                animateTo(scale, rotation + 90f)
            }
            ZoomButton(R.drawable.ic_restart_alt, "Về ban đầu") { reset() }
        }
    }
}

@Composable
private fun ZoomButton(@DrawableRes icon: Int, label: String, onClick: () -> Unit) {
    FilledTonalIconButton(onClick = onClick) {
        Icon(painterResource(icon), contentDescription = label)
    }
}
