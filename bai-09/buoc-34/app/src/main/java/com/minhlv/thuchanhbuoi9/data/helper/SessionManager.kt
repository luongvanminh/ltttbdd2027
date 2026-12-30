package com.minhlv.thuchanhbuoi9.data.helper

import android.content.Context
import android.content.SharedPreferences

// Chỉ lưu id người đang đăng nhập; thông tin chi tiết đọc từ database
object SessionManager {
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.applicationContext
            .getSharedPreferences("session", Context.MODE_PRIVATE)
    }

    fun save(userId: Int) {
        prefs.edit().putInt("userId", userId).apply()
    }

    fun currentUserId(): Int? {
        val id = prefs.getInt("userId", -1)
        return if (id == -1) null else id
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}
