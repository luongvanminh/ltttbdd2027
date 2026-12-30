package com.minhlv.thuchanhbuoi9.notification

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.minhlv.thuchanhbuoi9.MainActivity
import com.minhlv.thuchanhbuoi9.R
import com.minhlv.thuchanhbuoi9.data.model.OrderWithItems
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import java.util.concurrent.TimeUnit

// Nơi duy nhất tạo và hẹn giờ thông báo của ứng dụng
object Notifier {
    const val EXTRA_ORDER_ID = "order_id"
    private const val CHANNEL_ID = "shop_channel"

    // Nhãn phân biệt các loại thông báo
    private const val TAG_ACCOUNT = "account"
    private const val TAG_ORDER = "order"
    private const val TAG_DELETED = "deleted"
    private const val TAG_STOCK = "stock"

    private lateinit var appContext: Context

    fun init(context: Context) {
        appContext = context.applicationContext
        // Android 8 trở lên bắt buộc thông báo phải thuộc một kênh
        val channel = NotificationChannelCompat
            .Builder(CHANNEL_ID, NotificationManagerCompat.IMPORTANCE_HIGH)
            .setName("Shop notifications")
            .setDescription("Account, order and stock notifications")
            .build()
        NotificationManagerCompat.from(appContext).createNotificationChannel(channel)
    }

    // 1. Đăng ký thành công
    fun registered(user: UserModel) = show(
        tag = TAG_ACCOUNT,
        id = user.id,
        title = "Registration successful",
        text = "Welcome ${user.fullName}! Your account \"${user.username}\" is ready."
    )

    // 2. Chi tiết đơn hàng (được gọi sau khi thanh toán 1 phút)
    fun orderPlaced(detail: OrderWithItems) {
        val order = detail.order
        val text = buildString {
            appendLine("Total: \$${order.total} (shipping \$${order.shippingFee})")
            detail.items.forEach {
                appendLine("${it.productName} × ${it.quantity}: \$${it.subtotal}")
            }
            appendLine("Payment: ${order.payment}")
            append("Shipping: ${order.shipping}")
        }
        show(TAG_ORDER, order.id, "Order #${order.id} placed successfully", text, order.id)
    }

    // 3. Người dùng xóa đơn hàng
    fun orderDeleted(orderId: Int) = show(
        tag = TAG_DELETED,
        id = orderId,
        title = "Order deleted",
        text = "Order #$orderId has been deleted from your history."
    )

    // 4. Sản phẩm đã được mua hết
    fun soldOut(product: ProductModel) = show(
        tag = TAG_STOCK,
        id = product.id ?: 0,
        title = "Out of stock",
        text = "\"${product.name}\" is sold out."
    )

    // Hẹn 1 phút sau mới hiện thông báo đơn hàng
    fun scheduleOrderPlaced(orderId: Int, userId: Int) {
        val request = OneTimeWorkRequestBuilder<OrderNotificationWorker>()
            .setInitialDelay(1, TimeUnit.MINUTES)
            .setInputData(
                workDataOf(
                    OrderNotificationWorker.KEY_ORDER_ID to orderId,
                    OrderNotificationWorker.KEY_USER_ID to userId
                )
            )
            .build()
        WorkManager.getInstance(appContext)
            .enqueueUniqueWork(workName(orderId), ExistingWorkPolicy.REPLACE, request)
    }

    // Đơn bị xóa: hủy lịch hẹn và gỡ thông báo đơn hàng đang hiện
    fun cancelOrderPlaced(orderId: Int) {
        WorkManager.getInstance(appContext).cancelUniqueWork(workName(orderId))
        NotificationManagerCompat.from(appContext).cancel(TAG_ORDER, orderId)
    }

    private fun workName(orderId: Int) = "order_$orderId"

    // orderId khác null: bấm vào thông báo sẽ mở chi tiết đơn hàng
    @android.annotation.SuppressLint("MissingPermission")   // đã kiểm tra quyền ở đầu hàm
    private fun show(tag: String, id: Int, title: String, text: String, orderId: Int? = null) {
        // Android 13 trở lên: chưa được cấp quyền thì bỏ qua
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(appContext, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) return

        val intent = Intent(appContext, MainActivity::class.java).addFlags(
            Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                Intent.FLAG_ACTIVITY_SINGLE_TOP
        )
        if (orderId != null) intent.putExtra(EXTRA_ORDER_ID, orderId)
        // requestCode khác nhau để mỗi đơn giữ đúng mã đơn của mình
        val pendingIntent = PendingIntent.getActivity(
            appContext,
            orderId ?: 0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(appContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(text.substringBefore('\n'))
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)        // bấm xong thì tự mất
            .build()
        NotificationManagerCompat.from(appContext).notify(tag, id, notification)
    }
}
