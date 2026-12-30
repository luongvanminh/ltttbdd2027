@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.order

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi9.data.viewmodel.OrderViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.rememberOrderViewModel
import com.minhlv.thuchanhbuoi9.page.common.OrderDetailContent
import com.minhlv.thuchanhbuoi9.page.common.OrderState
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoButtonDefaults
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Trash
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.systemRed

// Chi tiết đơn hàng của người dùng: xem và xóa, không được sửa
@Composable
fun OrderDetail(
    orderId: Int,
    onBack: () -> Unit,
    orderViewModel: OrderViewModel = rememberOrderViewModel()
) {
    var confirmDelete by rememberSaveable { mutableStateOf(false) }
    // Tải đơn hàng; chỉ trả về nếu đúng chủ đơn và chưa xóa
    val state by produceState(OrderState(), orderId) {
        value = OrderState(isLoading = false, detail = orderViewModel.order(orderId))
    }

    OrderDetailContent(state, onBack) {
        CupertinoButton(
            onClick = { confirmDelete = true },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CupertinoButtonDefaults.tintedButtonColors()
        ) {
            CupertinoIcon(
                CupertinoIcons.Outlined.Trash,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = CupertinoColors.systemRed
            )
            Spacer(Modifier.width(8.dp))
            CupertinoText("Delete order", color = CupertinoColors.systemRed)
        }
    }

    if (confirmDelete) {
        DeleteOrderDialog(
            orderId = orderId,
            onConfirm = {
                confirmDelete = false
                orderViewModel.delete(orderId)
                onBack()
            },
            onDismiss = { confirmDelete = false }
        )
    }
}
