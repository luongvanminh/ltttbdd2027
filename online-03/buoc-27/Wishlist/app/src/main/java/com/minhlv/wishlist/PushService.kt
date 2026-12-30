package com.minhlv.wishlist

import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat

class PushService : Service() {
    private var client: PushClient? = null

    override fun onCreate() {
        super.onCreate()
        createChannel(this)
        val n = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Wishlist")
            .setContentText("Đang nhận thông báo từ cửa hàng")
            .setOngoing(true)
            .build()
        ServiceCompat.startForeground(
            this, 100, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
        )
        val prefs = getSharedPreferences("push", MODE_PRIVATE)
        client = PushClient(prefs) { p ->
            showNotification(this, p.id.toInt() + 1000, p.title, p.body)
        }.also { it.connect() }
    }

    // Android 15 trở lên: hết 6 giờ trong ngày thì hệ thống gọi hàm này, phải dừng ngay
    override fun onTimeout(startId: Int, fgsType: Int) = stopSelf()

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        client?.close()
        super.onDestroy()
    }
}
