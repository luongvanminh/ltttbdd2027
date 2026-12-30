package com.minhlv.thuchanhbuoi1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.util.Locale

// Bài 1
fun bai1(hoTen: String) {
    if (hoTen.isBlank()) {
        log("Vui lòng nhập họ tên")
        return
    }
    val ten = hoTen.trim().substringAfterLast(" ")
    log("Họ tên: ${hoTen.trim()}")
    log("Xin chào, $ten!")
}

@Composable
fun Bai1Screen(modifier: Modifier = Modifier) {
    InputForm(labels = listOf("Họ và tên"), modifier = modifier) { v ->
        bai1(v[0])
    }
}

// Bài 6
fun bai6(hoTen: String?, email: String?) {
    // a) độ dài họ tên, bằng 0 nếu là null
    log("Độ dài họ tên: ${hoTen?.length ?: 0}")

    // b) chỉ chạy khi hoTen khác null
    hoTen?.let { log("Họ tên viết hoa: ${it.uppercase()}") }

    // c) sau khi kiểm tra khác null thì dùng email như chuỗi bình thường
    if (email != null && email.contains("@")) {
        log("Tên miền: ${email.substringAfter("@")}")
    } else {
        log("Không có email hợp lệ")
    }

    // d) ép coi là khác null, sai thì gây lỗi
    try {
        log("Độ dài (dùng !!): ${hoTen!!.length}")
    } catch (e: NullPointerException) {
        log("Lỗi: hoTen là null nên !! gây NullPointerException")
    }
}
