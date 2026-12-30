@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.order

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.formatDateTime
import com.minhlv.thuchanhbuoi9.data.viewmodel.OrderViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.rememberOrderViewModel
import com.minhlv.thuchanhbuoi9.page.common.LoadingBox
import com.minhlv.thuchanhbuoi9.page.common.SwipeRevealItem
import io.github.robinpcrd.cupertino.CupertinoAlertDialog
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoSurface
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.cancel
import io.github.robinpcrd.cupertino.destructive
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.icons.outlined.Shippingbox
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun OrderList(
    onBack: () -> Unit,
    onDetail: (Int) -> Unit,
    orderViewModel: OrderViewModel = rememberOrderViewModel()
) {
    val orders by orderViewModel.orders.collectAsStateWithLifecycle()
    val list = orders
    // id của dòng đang mở nút Xóa (null: không có dòng nào mở)
    var openId by remember { mutableStateOf<Int?>(null) }
    // id của đơn đang chờ xác nhận xóa
    var deleteId by rememberSaveable { mutableStateOf<Int?>(null) }

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("My Orders") },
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
        if (list == null) {
            LoadingBox(Modifier.padding(innerPadding))
        } else if (list.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CupertinoText("No orders yet")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(list, key = { it.id }) { order ->
                    // Không truyền onEdit: đơn đã mua không được sửa
                    SwipeRevealItem(
                        isOpen = openId == order.id,
                        onOpenChange = { open -> openId = if (open) order.id else null },
                        onDelete = {
                            openId = null
                            deleteId = order.id
                        },
                        modifier = Modifier.animateItem()   // hiệu ứng khi xóa dòng
                    ) {
                        OrderRow(
                            order = order,
                            onClick = {
                                if (openId != null) openId = null else onDetail(order.id)
                            }
                        )
                    }
                }
            }
        }
    }

    deleteId?.let { id ->
        DeleteOrderDialog(
            orderId = id,
            onConfirm = {
                orderViewModel.delete(id)
                deleteId = null
            },
            onDismiss = { deleteId = null }
        )
    }
}

@Composable
private fun OrderRow(order: OrderModel, onClick: () -> Unit) {
    CupertinoSurface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CupertinoIcon(
                CupertinoIcons.Outlined.Shippingbox,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = CupertinoTheme.colorScheme.accent
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                CupertinoText("Order #${order.id}", style = CupertinoTheme.typography.headline)
                CupertinoText(
                    formatDateTime(order.createdAt),
                    color = CupertinoTheme.colorScheme.secondaryLabel
                )
            }
            CupertinoText("\$${order.total}", style = CupertinoTheme.typography.headline)
        }
    }
}

// Hộp thoại xác nhận xóa, dùng ở danh sách và màn hình chi tiết
@Composable
fun DeleteOrderDialog(orderId: Int, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    CupertinoAlertDialog(
        onDismissRequest = onDismiss,
        title = { CupertinoText("Delete order") },
        message = { CupertinoText("Delete order #$orderId from your history?") }
    ) {
        cancel(onClick = onDismiss) { CupertinoText("Cancel") }
        destructive(onClick = onConfirm) { CupertinoText("Delete") }
    }
}
