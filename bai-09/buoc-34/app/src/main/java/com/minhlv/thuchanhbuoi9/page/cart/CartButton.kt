@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.filled.Cart
import io.github.robinpcrd.cupertino.icons.outlined.Cart
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemRed

// Nút giỏ hàng trên thanh tiêu đề, kèm tổng số lượng sản phẩm
@Composable
fun CartButton(count: Int, onClick: () -> Unit) {
    CupertinoIconButton(onClick = onClick) {
        Box {
            CupertinoIcon(
                if (count > 0) CupertinoIcons.Filled.Cart else CupertinoIcons.Outlined.Cart,
                contentDescription = "Cart",
                modifier = Modifier.size(26.dp)
            )
            if (count > 0) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 6.dp, y = (-6).dp)
                        .size(16.dp)
                        .background(CupertinoColors.systemRed, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    CupertinoText(
                        if (count > 99) "99" else count.toString(),
                        color = Color.White,
                        style = CupertinoTheme.typography.caption2
                    )
                }
            }
        }
    }
}
