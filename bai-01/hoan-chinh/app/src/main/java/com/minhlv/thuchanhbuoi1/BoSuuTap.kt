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

// Bài 23
fun bai23() {
    // a) đếm số lần xuất hiện của mỗi từ
    val cau = "to be or not to be"
    val dem = mutableMapOf<String, Int>()
    for (tu in cau.split(" ")) {
        dem[tu] = (dem[tu] ?: 0) + 1
    }
    log("Số lần xuất hiện: $dem")
    for ((tu, soLan) in dem) {
        log("$tu: $soLan")
    }

    // b) từ xuất hiện nhiều nhất
    val nhieuNhat = dem.maxByOrNull { it.value }
    if (nhieuNhat != null) {
        log("Nhiều nhất: ${nhieuNhat.key} (${nhieuNhat.value} lần)")
    }

    // c) tra từ điển
    val tuDien = mapOf("hello" to "xin chào", "book" to "sách")
    for (tu in listOf("book", "pen")) {
        val nghia = tuDien[tu] ?: "không có trong từ điển"
        log("$tu = $nghia")
    }
}

// Bài 24
data class HocSinh(val ten: String, val lop: String, val diem: Double)

fun bai24() {
    val ds = listOf(
        HocSinh("An", "10A1", 8.5),
        HocSinh("Bình", "10A2", 4.5),
        HocSinh("Chi", "10A1", 9.0),
        HocSinh("Dũng", "10A2", 6.0),
        HocSinh("Em", "10A1", 5.5)
    )

    // a) tên các học sinh đạt
    val tenDat = ds.filter { it.diem >= 5.0 }.map { it.ten }
    log("Đạt (>= 5): $tenDat")

    // b) lớp 10A1 giảm dần theo điểm
    val lop10A1 = ds.filter { it.lop == "10A1" }.sortedByDescending { it.diem }
    val tenVaDiem = lop10A1.map { "${it.ten} (${it.diem})" }
    log("10A1 giảm dần: $tenVaDiem")

    // c) điểm trung bình lớp 10A2
    val tb10A2 = ds.filter { it.lop == "10A2" }.map { it.diem }.average()
    log("Điểm TB lớp 10A2: ${"%.2f".format(Locale.US, tb10A2)}")

    // d) điểm cao nhất
    val gioiNhat = ds.maxByOrNull { it.diem }
    log("Điểm cao nhất: ${gioiNhat?.ten}")

    // e) có ai dưới 5 điểm không
    log("Có học sinh dưới 5: ${ds.any { it.diem < 5.0 }}")

    // f) tìm một học sinh và cộng điểm
    val dung = ds.find { it.ten == "Dũng" }
    log("Tìm Dũng: $dung")
    val dungMoi = dung?.let { it.copy(diem = it.diem + 1.0) }
    log("Sau khi cộng điểm: $dungMoi")
}
