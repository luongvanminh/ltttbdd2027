package com.minhlv.wishlist

import android.app.Application
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class MyApp : Application() {
    lateinit var tracker: Tracker

    override fun onCreate() {
        super.onCreate()
        createChannel(this)
        tracker = Tracker(this)

        // Nhắc việc mỗi ngày. KEEP: đã có lịch thì giữ nguyên, không đặt lại
        val request = PeriodicWorkRequestBuilder<ReminderWorker>(1, TimeUnit.DAYS).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "reminder", ExistingPeriodicWorkPolicy.KEEP, request
        )

        // Gửi sự kiện mỗi 15 phút, chỉ khi có mạng
        val upload = PeriodicWorkRequestBuilder<UploadWorker>(15, TimeUnit.MINUTES)
            .setConstraints(
                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            ).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "upload-events", ExistingPeriodicWorkPolicy.KEEP, upload
        )
    }
}
