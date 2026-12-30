package com.minhlv.thuchanhbuoi1

// Bài 15
fun tinhThanhTien(donGia: Int, soLuong: Int = 1, giamGia: Int = 0): Int =
    donGia * soLuong - donGia * soLuong * giamGia / 100

fun lonNhat(a: Int, b: Int, c: Int) =
    if (a >= b && a >= c) a else if (b >= c) b else c

// Bài 16
fun tinhToan(a: Int, b: Int, phepToan: (Int, Int) -> Int): Int = phepToan(a, b)

fun apDungHaiLan(x: Int, f: (Int) -> Int): Int = f(f(x))

fun bai16() {
    // a) lambda gán vào biến
    val cong = { x: Int, y: Int -> x + y }
    val nhan: (Int, Int) -> Int = { x, y -> x * y }
    log("Cộng: ${tinhToan(6, 4, cong)}")
    log("Nhân: ${tinhToan(6, 4, nhan)}")

    // b) trailing lambda: viết ngoài dấu ngoặc
    val hieu = tinhToan(6, 4) { x, y -> x - y }
    val lonHon = tinhToan(6, 4) { x, y -> if (x > y) x else y }
    log("Hiệu: $hieu")
    log("Lớn hơn: $lonHon")

    // c) lambda một tham số dùng tên mặc định it
    val gapDoi = apDungHaiLan(3) { it * 2 }
    val congNam = apDungHaiLan(3) { it + 5 }
    log("Gấp đôi hai lần: $gapDoi")
    log("Cộng 5 hai lần: $congNam")
}

// Bài 17
fun kiemTraDangNhap(
    user: String,
    pass: String,
    thanhCong: (String) -> Unit,
    thatBai: (String) -> Unit
) {
    when {
        user.isBlank() || pass.isBlank() -> thatBai("thiếu thông tin")
        user == "admin" && pass == "123456" -> thanhCong(user)
        else -> thatBai("sai tài khoản hoặc mật khẩu")
    }
}

fun thuDangNhap(user: String, pass: String) {
    kiemTraDangNhap(
        user, pass,
        thanhCong = { ten -> log("Đăng nhập thành công: $ten") },
        thatBai = { lyDo -> log("Đăng nhập thất bại: $lyDo") }
    )
}
