package com.minhlv.thuchanhbuoi8.data.helper

import android.content.Context
import android.content.SharedPreferences
import com.minhlv.thuchanhbuoi8.data.model.UserModel

object SessionManager {
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.applicationContext
            .getSharedPreferences("session", Context.MODE_PRIVATE)
    }

    fun save(user: UserModel) {
        prefs.edit()
            .putInt("userId", user.id)
            .putString("username", user.username)
            .apply()
    }

    fun currentUser(): UserModel? {
        val id = prefs.getInt("userId", -1)
        val username = prefs.getString("username", null)
        return if (id != -1 && username != null) UserModel(id, username) else null
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}
