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

// Bài 2
fun bai2(a: Int, b: Int) {
    log("$a + $b = ${a + b}")
    log("$a - $b = ${a - b}")
    log("$a * $b = ${a * b}")
    if (b == 0) {
        log("Không thể chia cho 0")
    } else {
        log("$a / $b = ${a / b}")
        log("$a % $b = ${a % b}")
    }
}

// Bài 3
fun bai3(r: Double) {
    if (r < 0) {
        log("Bán kính phải không âm")
        return
    }
    val chuVi = 2 * Math.PI * r
    val dienTich = Math.PI * r * r
    log("Chu vi: ${"%.2f".format(Locale.US, chuVi)}")
    log("Diện tích: ${"%.2f".format(Locale.US, dienTich)}")
}

// Bài 4
fun bai4(n: Int) {
    if (n < 0) {
        log("N phải không âm")
        return
    }
    var conLai = n
    var tongTo = 0
    for (menhGia in listOf(100, 50, 20, 10, 5, 2, 1)) {
        val soTo = conLai / menhGia
        if (soTo > 0) {
            log("$menhGia x $soTo")
            tongTo += soTo
            conLai %= menhGia
        }
    }
    log("Tổng số tờ: $tongTo")
}

// Bài 5
fun bai5(tong: Int, soMon: Int) {
    if (soMon <= 0) {
        log("Số môn phải lớn hơn 0")
        return
    }
    val chiaNguyen = tong / soMon
    val trungBinh = tong.toDouble() / soMon
    val xepLoai: Char = when {
        trungBinh >= 8.0 -> 'A'
        trungBinh >= 6.5 -> 'B'
        else -> 'C'
    }
    val dat: Boolean = trungBinh >= 5.0
    log("Chia nguyên: $chiaNguyen")
    log("Trung bình: ${"%.2f".format(Locale.US, trungBinh)}")
    log("Xếp loại: $xepLoai")
    log("Đạt: $dat")
}
