package com.minhlv.thuchanhbuoi5.data.local

import android.content.Context
import androidx.datastore.preferences.SharedPreferencesMigration
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.minhlv.thuchanhbuoi5.data.model.Account
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Khai báo DataStore MỘT lần duy nhất, ở mức file (ngoài class).
// SharedPreferencesMigration chuyển dữ liệu cũ trong account_prefs sang DataStore.
private val Context.accountDataStore by preferencesDataStore(
    name = "account_datastore",
    produceMigrations = { context ->
        listOf(SharedPreferencesMigration(context, "account_prefs"))
    }
)

// Lưu và đọc tài khoản bằng Preferences DataStore
class AccountStore(context: Context) {

    private val dataStore = context.applicationContext.accountDataStore

    // Luồng dữ liệu: mỗi khi dữ liệu thay đổi, Flow phát ra tài khoản mới
    // (null: chưa có tài khoản)
    val account: Flow<Account?> = dataStore.data.map { prefs ->
        val name = prefs[KEY_NAME] ?: return@map null
        Account(
            fullName = name,
            gender = prefs[KEY_GENDER] ?: "Other",
            birthDate = prefs[KEY_BIRTH] ?: 0L,
            email = prefs[KEY_EMAIL] ?: "",
            phone = prefs[KEY_PHONE] ?: "",
            address = prefs[KEY_ADDRESS] ?: ""
        )
    }

    // Ghi dữ liệu: hàm suspend nên phải gọi trong coroutine
    suspend fun save(account: Account) {
        dataStore.edit { prefs ->
            prefs[KEY_NAME] = account.fullName
            prefs[KEY_GENDER] = account.gender
            prefs[KEY_BIRTH] = account.birthDate
            prefs[KEY_EMAIL] = account.email
            prefs[KEY_PHONE] = account.phone
            prefs[KEY_ADDRESS] = account.address
        }
    }

    // Xóa toàn bộ dữ liệu
    suspend fun delete() {
        dataStore.edit { it.clear() }
    }

    // Khóa có kiểu: stringPreferencesKey cho String, longPreferencesKey cho Long
    private companion object {
        val KEY_NAME = stringPreferencesKey("full_name")
        val KEY_GENDER = stringPreferencesKey("gender")
        val KEY_BIRTH = longPreferencesKey("birth_date")
        val KEY_EMAIL = stringPreferencesKey("email")
        val KEY_PHONE = stringPreferencesKey("phone")
        val KEY_ADDRESS = stringPreferencesKey("address")
    }
}
