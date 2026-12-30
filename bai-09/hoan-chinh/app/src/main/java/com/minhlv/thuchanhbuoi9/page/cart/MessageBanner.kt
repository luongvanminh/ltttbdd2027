@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.cart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.robinpcrd.cupertino.CupertinoSurface
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import kotlinx.coroutines.delay

// Thông báo ngắn trượt lên từ cuối màn hình rồi tự ẩn sau 2 giây
@Composable
fun MessageBanner(
    message: String?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Giữ lại nội dung cũ để chữ không mất trong lúc đang trượt xuống
    var text by remember { mutableStateOf("") }
    LaunchedEffect(message) {
        if (message != null) {
            text = message
            delay(2_000)
            onDismiss()
        }
    }

    AnimatedVisibility(
        visible = message != null,
        modifier = modifier,
        enter = slideInVertically { it } + fadeIn(),
        exit = slideOutVertically { it } + fadeOut()
    ) {
        CupertinoSurface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = CupertinoTheme.shapes.medium,
            color = Color(0xEE333333)
        ) {
            CupertinoText(text, modifier = Modifier.padding(16.dp), color = Color.White)
        }
    }
}
