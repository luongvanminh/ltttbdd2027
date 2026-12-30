package com.minhlv.thuchanhbuoi1

import java.util.Locale

// Bài 22
fun bai22() {
    val diem = listOf(7.5, 9.0, 4.0, 8.5, 9.0, 6.0, 4.0)

    // a) thống kê
    val cao = diem.maxOrNull() ?: 0.0
    val thap = diem.minOrNull() ?: 0.0
    val tb = "%.2f".format(Locale.US, diem.average())
    log("Số điểm: ${diem.size}, cao nhất: $cao, thấp nhất: $thap, trung bình: $tb")

    // b) lọc
    val tuNamTroLen = diem.filter { it >= 5.0 }
    log("Điểm >= 5: $tuNamTroLen")

    // c) biến đổi từng phần tử
    val congThem = diem.map { minOf(it + 0.5, 10.0) }
    log("Cộng 0.5 (tối đa 10): $congThem")

    // d) bỏ trùng và kiểm tra có trong danh sách
    log("Điểm khác nhau: ${diem.toSet()}")
    log("Có điểm 10: ${10.0 in diem}")

    // e) sắp giảm dần
    log("Giảm dần: ${diem.sortedDescending()}")

    // danh sách thay đổi được
    val ds = diem.toMutableList()
    ds.add(10.0)
    ds.remove(4.0)
    log("Sau khi thêm 10.0 và xóa một điểm 4.0: $ds")
}
