package com.minhlv.wishlist

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

const val CHANNEL_ID = "wishlist"

fun createChannel(context: Context) {
    val channel = NotificationChannel(
        CHANNEL_ID, "Wishlist", NotificationManager.IMPORTANCE_DEFAULT
    )
    channel.description = "Nhắc nhở và tin khuyến mãi"
    context.getSystemService(NotificationManager::class.java)
        .createNotificationChannel(channel)
}

fun showNotification(context: Context, id: Int, title: String, text: String) {
    val allowed = ContextCompat.checkSelfPermission(
        context, Manifest.permission.POST_NOTIFICATIONS
    ) == PackageManager.PERMISSION_GRANTED
    if (!allowed) return                               // chưa có quyền thì thôi, không báo lỗi

    val open = PendingIntent.getActivity(              // việc sẽ làm khi bấm vào thông báo
        context, 0,
        Intent(context, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
    )
    val n = NotificationCompat.Builder(context, CHANNEL_ID)
        .setSmallIcon(R.drawable.ic_notification)
        .setContentTitle(title)
        .setContentText(text)
        .setContentIntent(open)
        .setAutoCancel(true)                           // bấm xong thì tự biến mất
        .build()
    NotificationManagerCompat.from(context).notify(id, n)
}
