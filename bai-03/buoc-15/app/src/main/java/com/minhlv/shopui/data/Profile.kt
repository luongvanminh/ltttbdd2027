package com.minhlv.shopui.data

data class Profile(
    val name: String,
    val email: String,
    val phone: String
)

val sampleProfile = Profile("Lương Văn Minh", "minh@example.com", "0901234567")

// Mỗi hàm trả về câu báo lỗi, hoặc null khi dữ liệu hợp lệ
fun nameError(name: String): String? =
    if (name.isBlank()) "Name is required" else null

fun emailError(email: String): String? = when {
    email.isBlank() -> "Email is required"
    !Regex("[^@\\s]+@[^@\\s]+\\.[^@\\s]+").matches(email.trim()) -> "Use the form name@example.com"
    else -> null
}

fun phoneError(phone: String): String? = when {
    phone.isBlank() -> "Phone is required"
    phone.length != 10 || !phone.startsWith("0") -> "Phone has 10 digits and starts with 0"
    else -> null
}
