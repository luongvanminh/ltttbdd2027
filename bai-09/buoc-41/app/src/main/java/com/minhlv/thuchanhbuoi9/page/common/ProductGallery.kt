@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Xmark
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import kotlinx.coroutines.launch

// Lớn nhanh đến đúng cỡ rồi nảy 4 lần, lần sau thấp hơn lần trước
private val BounceFourTimes = Easing { fraction ->
    // Đoạn đầu dài 1, bốn lần nảy dài 1.2, 0.72, 0.432 và 0.2592
    var time = fraction * 3.6112f
    if (time <= 1f) return@Easing time * time
    time -= 1f
    var half = 0.6f                         // nửa độ dài của lần nảy đang xét
    repeat(3) {
        if (time > 2 * half) {
            time -= 2 * half
            half *= 0.6f                    // lần nảy sau ngắn hơn
        }
    }
    1f - (half * half - (time - half) * (time - half)).coerceAtLeast(0f)
}

// Các hình của sản phẩm: kéo ngang để xem, bấm vào một hình để phóng to
@Composable
fun ProductGallery(images: List<String>) {
    val pagerState = rememberPagerState { images.size }
    val scope = rememberCoroutineScope()
    var isFullScreen by rememberSaveable { mutableStateOf(false) }

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        contentPadding = PaddingValues(horizontal = 40.dp),     // lộ một phần hình kế bên
        pageSpacing = 12.dp
    ) { page ->
        ProductImage(
            url = images[page],
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(20.dp))
                .clickable(onClickLabel = "Full screen") { isFullScreen = true },
            contentScale = ContentScale.Crop
        )
    }
    if (images.size > 1) PageDots(images.size, pagerState.currentPage)

    if (isFullScreen) {
        FullScreenGallery(
            images = images,
            startPage = pagerState.currentPage,
            onClose = { page ->
                isFullScreen = false
                // Đang xem hình nào thì quay về đúng hình đó
                scope.launch { pagerState.scrollToPage(page) }
            }
        )
    }
}

// Các chấm tròn cho biết đang ở hình thứ mấy
@Composable
private fun PageDots(count: Int, current: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        repeat(count) { index ->
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(
                        if (index == current) CupertinoTheme.colorScheme.accent
                        else CupertinoTheme.colorScheme.tertiaryLabel
                    )
            )
        }
    }
}

// Xem toàn màn hình trên nền đen, vẫn kéo ngang được
@Composable
private fun FullScreenGallery(
    images: List<String>,
    startPage: Int,
    onClose: (Int) -> Unit
) {
    val pagerState = rememberPagerState(startPage) { images.size }
    // Bắt đầu nhỏ, lớn dần đến 1 là đúng cỡ
    val scale = remember { Animatable(0.3f) }
    LaunchedEffect(Unit) {
        scale.animateTo(1f, tween(durationMillis = 1500, easing = BounceFourTimes))
    }

    Dialog(
        onDismissRequest = { onClose(pagerState.currentPage) },     // bấm Back
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize().scale(scale.value)
            ) { page ->
                // Fit: thấy trọn tấm hình, không bị cắt
                ProductImage(images[page], Modifier.fillMaxSize(), ContentScale.Fit)
            }
            CupertinoIconButton(
                onClick = { onClose(pagerState.currentPage) },
                modifier = Modifier.align(Alignment.TopEnd).systemBarsPadding().padding(8.dp)
            ) {
                CupertinoIcon(
                    CupertinoIcons.Outlined.Xmark,
                    contentDescription = "Close",
                    tint = Color.White
                )
            }
            CupertinoText(
                "${pagerState.currentPage + 1} / ${images.size}",
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .systemBarsPadding()
                    .padding(16.dp),
                color = Color.White
            )
        }
    }
}
