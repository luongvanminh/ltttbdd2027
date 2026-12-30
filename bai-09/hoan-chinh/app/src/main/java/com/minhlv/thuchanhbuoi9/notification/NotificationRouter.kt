package com.minhlv.thuchanhbuoi9.notification

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// Nhớ đơn hàng cần mở khi người dùng bấm vào thông báo.
// Chưa đăng nhập thì giá trị được giữ lại đến khi đăng nhập xong.
object NotificationRouter {
    private val _orderId = MutableStateFlow<Int?>(null)
    val orderId = _orderId.asStateFlow()

    fun handle(intent: Intent) {
        // Mở lại từ danh sách ứng dụng gần đây thì không mở đơn hàng cũ
        if ((intent.flags and Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0) return
        val id = intent.getIntExtra(Notifier.EXTRA_ORDER_ID, -1)
        if (id > 0) _orderId.value = id
    }

    fun consume() {
        _orderId.value = null
    }
}

// Mỗi khu gọi hàm này và tự quyết định mở màn hình chi tiết nào
@Composable
fun OpenOrderFromNotification(open: (Int) -> Unit) {
    val orderId by NotificationRouter.orderId.collectAsStateWithLifecycle()

    LaunchedEffect(orderId) {
        orderId?.let {
            open(it)
            NotificationRouter.consume()
        }
    }
}
