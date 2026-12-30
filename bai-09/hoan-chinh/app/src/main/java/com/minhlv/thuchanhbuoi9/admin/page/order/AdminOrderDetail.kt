package com.minhlv.thuchanhbuoi9.admin.page.order

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.admin.viewmodel.AdminOrderViewModel
import com.minhlv.thuchanhbuoi9.page.common.OrderDetailContent
import com.minhlv.thuchanhbuoi9.page.common.OrderState

// Chi tiết đơn hàng trong khu admin: chỉ xem
@Composable
fun AdminOrderDetail(
    orderId: Int,
    adminId: Int,
    onBack: () -> Unit,
    adminViewModel: AdminOrderViewModel = viewModel()
) {
    val state by produceState(OrderState(), orderId) {
        value = OrderState(isLoading = false, detail = adminViewModel.order(orderId, adminId))
    }

    OrderDetailContent(state, onBack)
}
