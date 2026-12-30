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

// Bài 19
object CauHinh {
    const val TEN_TRUONG = "HUFLIT"
    var diemDat = 5.0
}

class SinhVien(val ten: String, val diem: Double) {
    lateinit var lop: String

    init {
        soLuong++
    }

    fun daDat() = diem >= CauHinh.diemDat

    companion object {
        var soLuong = 0

        fun taoMacDinh(ten: String) = SinhVien(ten, 0.0)
    }
}

fun bai19() {
    val s1 = SinhVien("An", 8.0)
    val s2 = SinhVien("Bình", 4.5)
    val s3 = SinhVien.taoMacDinh("Chi")
    log("Số sinh viên: ${SinhVien.soLuong}")
    log("Mặc định: ${s3.ten}, ${s3.diem}")
    log("${s1.ten} đạt: ${s1.daDat()}")
    log("${s2.ten} đạt: ${s2.daDat()}")

    CauHinh.diemDat = 4.0
    log("${s2.ten} đạt (ngưỡng ${CauHinh.diemDat}): ${s2.daDat()}")
    log("Trường: ${CauHinh.TEN_TRUONG}")

    try {
        log("Lớp: ${s1.lop}")
    } catch (e: UninitializedPropertyAccessException) {
        log("Chưa gán lớp (lateinit chưa khởi tạo)")
    }
    s1.lop = "22DTH1"
    log("Lớp: ${s1.lop}")
}

// Bài 20
open class HinhHoc(val ten: String) {
    open fun dienTich(): Double = 0.0

    fun moTa(): String {
        val s = "%.2f".format(Locale.US, dienTich())
        return "$ten có diện tích $s"
    }
}

class HinhChuNhat(val dai: Double, val rong: Double) : HinhHoc("Hình chữ nhật") {
    override fun dienTich() = dai * rong
}

class HinhTron(val r: Double) : HinhHoc("Hình tròn") {
    override fun dienTich() = Math.PI * r * r
}

fun bai20() {
    val danhSach = listOf(HinhChuNhat(4.0, 3.0), HinhTron(2.0), HinhHoc("Hình chưa xác định"))
    for (hinh in danhSach) {
        log(hinh.moTa())
    }
}
