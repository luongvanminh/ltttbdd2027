package com.minhlv.thuchanhbuoi9.data.local

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.minhlv.thuchanhbuoi9.data.model.UserModel

@Entity(
    tableName = "users",
    indices = [Index(value = ["username"], unique = true)]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(collate = ColumnInfo.NOCASE) val username: String,
    @ColumnInfo(name = "password_hash") val passwordHash: String,
    val salt: String,
    val fullName: String,
    val gender: String,
    val birthDate: Long,
    val email: String,
    val phone: String,
    val address: String,
    val role: String
) {
    // Chuyển sang đối tượng dùng cho giao diện (bỏ mật khẩu)
    fun toModel() = UserModel(
        id, username, fullName, gender, birthDate, email, phone, address, role
    )
}
