package com.minhlv.thuchanhbuoi9.notification

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService

// WorkManager chạy lớp này khi đến giờ hẹn, kể cả khi ứng dụng đã đóng
class OrderNotificationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val orderId = inputData.getInt(KEY_ORDER_ID, -1)
        val userId = inputData.getInt(KEY_USER_ID, -1)
        // Hệ thống có thể vừa mở lại tiến trình nên phải khởi tạo
        DatabaseService.init(applicationContext)
        Notifier.init(applicationContext)
        // Đơn đã bị xóa thì không thông báo nữa
        val detail = DatabaseService.instance.orderForUser(orderId, userId)
        if (detail != null) Notifier.orderPlaced(detail)
        return Result.success()
    }

    companion object {
        const val KEY_ORDER_ID = "order_id"
        const val KEY_USER_ID = "user_id"
    }
}
