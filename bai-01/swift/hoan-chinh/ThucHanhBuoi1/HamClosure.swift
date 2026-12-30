import Foundation

// Bài 15
func tinhThanhTien(donGia: Int, soLuong: Int = 1, giamGia: Int = 0) -> Int {
    donGia * soLuong - donGia * soLuong * giamGia / 100
}

func lonNhat(_ a: Int, _ b: Int, _ c: Int) -> Int {
    a >= b && a >= c ? a : (b >= c ? b : c)
}

// Bài 16
func tinhToan(_ a: Int, _ b: Int, phepToan: (Int, Int) -> Int) -> Int {
    phepToan(a, b)
}

func apDungHaiLan(_ x: Int, f: (Int) -> Int) -> Int {
    f(f(x))
}

func bai16() {
    // a) closure gán vào biến
    let cong = { (x: Int, y: Int) in x + y }
    let nhan: (Int, Int) -> Int = { x, y in x * y }
    log("Cộng: \(tinhToan(6, 4, phepToan: cong))")
    log("Nhân: \(tinhToan(6, 4, phepToan: nhan))")

    // b) trailing closure: viết ngoài dấu ngoặc
    let hieu = tinhToan(6, 4) { x, y in x - y }
    let lonHon = tinhToan(6, 4) { x, y in x > y ? x : y }
    log("Hiệu: \(hieu)")
    log("Lớn hơn: \(lonHon)")

    // c) $0 là tham số đầu tiên
    let gapDoi = apDungHaiLan(3) { $0 * 2 }
    let congNam = apDungHaiLan(3) { $0 + 5 }
    log("Gấp đôi hai lần: \(gapDoi)")
    log("Cộng 5 hai lần: \(congNam)")
}

// Bài 17
func kiemTraDangNhap(
    _ user: String,
    _ pass: String,
    thanhCong: (String) -> Void,
    thatBai: (String) -> Void
) {
    if user.isEmpty || pass.isEmpty {
        thatBai("thiếu thông tin")
    } else if user == "admin" && pass == "123456" {
        thanhCong(user)
    } else {
        thatBai("sai tài khoản hoặc mật khẩu")
    }
}

func thuDangNhap(_ user: String, _ pass: String) {
    kiemTraDangNhap(
        user, pass,
        thanhCong: { ten in log("Đăng nhập thành công: \(ten)") },
        thatBai: { lyDo in log("Đăng nhập thất bại: \(lyDo)") }
    )
}
