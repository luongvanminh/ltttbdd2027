package com.minhlv.thuchanhonline2.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhonline2.R
import com.minhlv.thuchanhonline2.model.Product
import com.minhlv.thuchanhonline2.model.formatPrice
import kotlinx.coroutines.delay

private val LikeColor = Color(0xFFD32F2F)

@Composable
fun LikeCard(
    product: Product,
    liked: Boolean,
    onOpen: () -> Unit,
    onLike: () -> Unit,
    onToggleLike: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Màu tim tự chuyển dần khi liked đổi
    val heartColor by animateColorAsState(
        targetValue = if (liked) LikeColor else MaterialTheme.colorScheme.outline,
        animationSpec = tween(300),
        label = "heartColor"
    )

    // Mỗi lần nhấn đúp thì burst tăng 1, tim lớn hiện ra rồi biến mất
    var burst by remember { mutableIntStateOf(0) }
    val burstScale = remember { Animatable(0f) }
    LaunchedEffect(burst) {
        if (burst == 0) return@LaunchedEffect
        burstScale.snapTo(0f)
        burstScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        delay(250)
        burstScale.animateTo(0f, tween(200))
    }
    var menuOpen by remember { mutableStateOf(false) }

    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.combinedClickable(
                onClick = onOpen,
                onLongClickLabel = "Mở menu",
                onLongClick = { menuOpen = true },
                onDoubleClick = {
                    burst++
                    onLike()
                }
            )
        ) {
            Box(contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(product.image),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.6f)
                )
                Icon(
                    painter = painterResource(R.drawable.ic_favorite),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(96.dp)
                        .graphicsLayer {
                            scaleX = burstScale.value
                            scaleY = burstScale.value
                        }
                )
            }
            Row(
                modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(product.name, style = MaterialTheme.typography.titleMedium)
                    Text(formatPrice(product.price), color = LikeColor)
                }
                IconButton(onClick = onToggleLike) {
                    Icon(
                        painter = painterResource(
                            if (liked) R.drawable.ic_favorite else R.drawable.ic_favorite_border
                        ),
                        contentDescription = if (liked) "Bỏ thích" else "Thích",
                        tint = heartColor
                    )
                }
                // Nút ba chấm mở cùng menu, dành cho người không nhấn giữ được
                Box {
                    IconButton(onClick = { menuOpen = true }) {
                        Icon(painterResource(R.drawable.ic_more_vert), contentDescription = "Mở menu")
                    }
                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                        DropdownMenuItem(
                            text = { Text("Xem ảnh") },
                            onClick = { menuOpen = false; onOpen() }
                        )
                        DropdownMenuItem(
                            text = { Text(if (liked) "Bỏ thích" else "Thích") },
                            onClick = { menuOpen = false; onToggleLike() }
                        )
                        DropdownMenuItem(
                            text = { Text("Xóa khỏi danh sách") },
                            onClick = { menuOpen = false; onRemove() }
                        )
                    }
                }
            }
        }
    }
}
