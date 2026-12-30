@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.order

import androidx.compose.runtime.Composable
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Shippingbox
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionLink
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Chỗ bấm trong mục User để xem các đơn hàng đã mua
@Composable
fun OrderSection(onOpenOrders: () -> Unit) {
    CupertinoSection(title = { CupertinoText("Shopping") }) {
        SectionLink(
            onClick = onOpenOrders,
            icon = {
                CupertinoIcon(
                    CupertinoIcons.Outlined.Shippingbox,
                    contentDescription = null,
                    tint = CupertinoTheme.colorScheme.accent
                )
            }
        ) {
            CupertinoText("Purchased orders")
        }
    }
}
