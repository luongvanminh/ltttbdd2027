@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi9.data.model.OrderWithItems
import com.minhlv.thuchanhbuoi9.data.model.formatDateTime
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionItem
import io.github.robinpcrd.cupertino.section.SectionScope
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Trạng thái tải một đơn hàng
data class OrderState(
    val isLoading: Boolean = true,
    val detail: OrderWithItems? = null      // null sau khi tải: không được xem
)

// Màn hình chi tiết đơn hàng dùng chung cho hai khu.
// Đơn hàng chỉ để xem, không có chức năng sửa; footer là phần nút ở cuối trang.
@Composable
fun OrderDetailContent(
    state: OrderState,
    onBack: () -> Unit,
    footer: @Composable () -> Unit = {}
) {
    val detail = state.detail

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Order Detail") },
                navigationIcon = {
                    CupertinoIconButton(onClick = onBack) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.ChevronBackward,
                            contentDescription = "Back"
                        )
                    }
                },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        if (state.isLoading) {
            LoadingBox(Modifier.padding(innerPadding))
        } else if (detail == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                CupertinoText(
                    "Order not found or you do not have permission to view it",
                    textAlign = TextAlign.Center
                )
            }
        } else {
            val order = detail.order

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
            ) {
                CupertinoSection(title = { CupertinoText("Order #${order.id}") }) {
                    OrderField("Date", formatDateTime(order.createdAt))
                    if (order.deletedByUser) {
                        OrderField("Status", "Deleted by customer")
                    }
                }
                CupertinoSection(title = { CupertinoText("Products") }) {
                    detail.items.forEach { item ->
                        OrderField(
                            "${item.productName} × ${item.quantity}",
                            "\$${item.subtotal}"
                        )
                    }
                }
                CupertinoSection(title = { CupertinoText("Delivery to") }) {
                    SectionItem {
                        Column {
                            CupertinoText(
                                order.receiverName,
                                style = CupertinoTheme.typography.headline
                            )
                            CupertinoText(order.phone.ifBlank { "No phone number" })
                            CupertinoText(order.address.ifBlank { "No address" })
                        }
                    }
                }
                CupertinoSection(title = { CupertinoText("Payment") }) {
                    OrderField("Payment method", order.payment)
                    OrderField("Shipping method", order.shipping)
                    OrderField("Subtotal", "\$${order.subtotal}")
                    OrderField("Shipping fee", "\$${order.shippingFee}")
                    OrderField("Total", "\$${order.total}")
                }
                footer()
            }
        }
    }
}

// Một dòng: nhãn bên trái, giá trị bên phải
@Composable
private fun SectionScope.OrderField(label: String, value: String) {
    SectionItem(trailingContent = { CupertinoText(value) }) {
        CupertinoText(label)
    }
}
