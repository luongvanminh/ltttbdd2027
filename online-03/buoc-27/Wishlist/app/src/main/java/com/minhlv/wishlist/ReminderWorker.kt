package com.minhlv.wishlist

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker(ctx: Context, params: WorkerParameters) :
    CoroutineWorker(ctx, params) {

    override suspend fun doWork(): Result {
        val left = WishlistStore(applicationContext).load().count { !it.bought }
        if (left > 0) {
            showNotification(applicationContext, 1, "Wishlist", "Bạn còn $left món chưa mua")
        }
        return Result.success()
    }
}
