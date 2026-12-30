package com.minhlv.thuchanhbuoi1

import java.util.Locale

// Bài 18
class TaiKhoan(val chuTaiKhoan: String, soDuBanDau: Int) {
    private var soDu = soDuBanDau

    init {
        log("Tạo tài khoản cho $chuTaiKhoan")
    }

    constructor(chuTaiKhoan: String) : this(chuTaiKhoan, 0)

    val laVip: Boolean
        get() = soDu >= 1_000_000

    fun nap(soTien: Int) {
        if (soTien <= 0) {
            log("Số tiền nạp phải lớn hơn 0")
            return
        }
        soDu += soTien
        log("Nạp $soTien, số dư: $soDu")
    }

    fun rut(soTien: Int): Boolean {
        if (soTien <= 0 || soTien > soDu) {
            log("Không thể rút $soTien (số dư: $soDu)")
            return false
        }
        soDu -= soTien
        log("Rút $soTien, số dư: $soDu")
        return true
    }
}

fun bai18() {
    val minh = TaiKhoan("Minh")
    minh.nap(500000)
    minh.rut(700000)
    minh.rut(200000)
    log("Minh là VIP: ${minh.laVip}")

    val binh = TaiKhoan("Bình", 2_000_000)
    log("Bình là VIP: ${binh.laVip}")
    // binh.soDu = 0   // Lỗi biên dịch: soDu là private
}

// Bài 21
data class ToaDo(val x: Int, val y: Int)

fun bai21() {
    val a = ToaDo(3, 4)
    val b = a.copy(y = 10)
    log("a = $a")
    log("b = $b")

    // so sánh theo nội dung
    log("a == ToaDo(3, 4): ${a == ToaDo(3, 4)}")
    log("a == b: ${a == b}")

    // phân rã a thành hai biến
    val (x, y) = a
    log("Khoảng cách đến gốc: ${Math.sqrt((x * x + y * y).toDouble())}")

    // Set bỏ phần tử trùng
    val tapHop = setOf(a, ToaDo(3, 4), b)
    log("Số phần tử trong Set: ${tapHop.size}")
}
