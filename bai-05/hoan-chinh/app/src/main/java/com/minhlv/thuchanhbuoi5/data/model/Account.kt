package com.minhlv.thuchanhbuoi5.data.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// Thông tin tài khoản (không lưu mật khẩu)
data class Account(
    val fullName: String,
    val gender: String,
    val birthDate: Long,      // mili giây UTC
    val email: String,
    val phone: String,
    val address: String
)

// Ba giá trị giới tính, dùng cho biểu mẫu và để chọn ảnh đại diện
val GENDERS = listOf("Male", "Female", "Other")

// Đổi mili giây UTC thành chuỗi ngày/tháng/năm
fun formatDate(millis: Long): String {
    if (millis == 0L) return "N/A"
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.US)
    formatter.timeZone = TimeZone.getTimeZone("UTC")
    return formatter.format(Date(millis))
}
