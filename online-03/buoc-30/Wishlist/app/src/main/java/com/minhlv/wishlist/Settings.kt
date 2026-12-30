package com.minhlv.wishlist

import android.content.Context
import java.util.UUID

class Settings(context: Context) {
    private val p = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    var pushEnabled: Boolean
        get() = p.getBoolean("push", false)
        set(v) { p.edit().putBoolean("push", v).apply() }

    var trackingAllowed: Boolean
        get() = p.getBoolean("tracking", false)        // mặc định TẮT
        set(v) { p.edit().putBoolean("tracking", v).apply() }

    val installId: String                              // số ngẫu nhiên, tạo một lần
        get() = p.getString("installId", null) ?: UUID.randomUUID().toString()
            .also { p.edit().putString("installId", it).apply() }
}
