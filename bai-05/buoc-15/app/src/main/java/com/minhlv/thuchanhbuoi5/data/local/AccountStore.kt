package com.minhlv.thuchanhbuoi5.data.local

import android.content.Context
import androidx.core.content.edit
import com.minhlv.thuchanhbuoi5.data.model.Account

// Lưu và đọc tài khoản bằng SharedPreferences (file account_prefs.xml)
class AccountStore(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("account_prefs", Context.MODE_PRIVATE)

    // Ghi từng trường; edit { } tự gọi apply() khi kết thúc khối lệnh
    fun save(account: Account) {
        prefs.edit {
            putString(KEY_NAME, account.fullName)
            putString(KEY_GENDER, account.gender)
            putLong(KEY_BIRTH, account.birthDate)
            putString(KEY_EMAIL, account.email)
            putString(KEY_PHONE, account.phone)
            putString(KEY_ADDRESS, account.address)
        }
    }

    // Đọc lại; trả về null nếu chưa có tài khoản
    fun load(): Account? {
        val name = prefs.getString(KEY_NAME, null) ?: return null
        return Account(
            fullName = name,
            gender = prefs.getString(KEY_GENDER, "Other").orEmpty(),
            birthDate = prefs.getLong(KEY_BIRTH, 0L),
            email = prefs.getString(KEY_EMAIL, "").orEmpty(),
            phone = prefs.getString(KEY_PHONE, "").orEmpty(),
            address = prefs.getString(KEY_ADDRESS, "").orEmpty()
        )
    }

    // Xóa toàn bộ dữ liệu trong file
    fun delete() {
        prefs.edit { clear() }
    }

    private companion object {
        const val KEY_NAME = "full_name"
        const val KEY_GENDER = "gender"
        const val KEY_BIRTH = "birth_date"
        const val KEY_EMAIL = "email"
        const val KEY_PHONE = "phone"
        const val KEY_ADDRESS = "address"
    }
}
