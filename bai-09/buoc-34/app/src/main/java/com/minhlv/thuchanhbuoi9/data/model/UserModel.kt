package com.minhlv.thuchanhbuoi9.data.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// Người dùng đang đăng nhập (không chứa mật khẩu)
data class UserModel(
    val id: Int,
    val username: String,
    val fullName: String,
    val gender: String,
    val birthDate: Long,        // mili giây UTC, 0: chưa có
    val email: String,
    val phone: String,
    val address: String,
    val role: String
) {
    val isAdmin: Boolean get() = role == ROLE_ADMIN

    companion object {
        // Hai quyền của hệ thống
        const val ROLE_ADMIN = "admin"      // quản trị: thêm, sửa, xóa dữ liệu
        const val ROLE_USER = "user"        // người dùng: xem, đánh giá, mua hàng
    }
}

// Dữ liệu nhập ở màn hình đăng ký
data class RegisterForm(
    val username: String = "",
    val password: String = "",
    val confirm: String = "",
    val fullName: String = "",
    val gender: String = "Male",
    val birthDate: Long? = null,
    val email: String = "",
    val phone: String = "",
    val address: String = ""
)

// Đổi mili giây UTC thành chuỗi ngày/tháng/năm
fun formatDate(millis: Long): String {
    if (millis == 0L) return "N/A"
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.US)
    formatter.timeZone = TimeZone.getTimeZone("UTC")
    return formatter.format(Date(millis))
}
