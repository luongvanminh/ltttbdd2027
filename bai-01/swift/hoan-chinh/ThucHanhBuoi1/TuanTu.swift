import SwiftUI

// Bài 1
func bai1(_ hoTen: String) {
    let chuoi = hoTen.trimmingCharacters(in: .whitespaces)
    if chuoi.isEmpty {
        log("Vui lòng nhập họ tên")
        return
    }
    let ten = chuoi.split(separator: " ").last ?? ""
    log("Họ tên: \(chuoi)")
    log("Xin chào, \(ten)!")
}

struct Bai1Screen: View {
    var body: some View {
        InputForm(labels: ["Họ và tên"]) { v in
            bai1(v[0])
        }
    }
}

// Bài 6
func bai6(hoTen: String?, email: String?) {
    // a) độ dài họ tên, bằng 0 nếu là nil
    log("Độ dài họ tên: \(hoTen?.count ?? 0)")

    // b) chỉ chạy khi hoTen khác nil
    if let hoTen {
        log("Họ tên viết hoa: \(hoTen.uppercased())")
    }

    // c) chỉ khi email khác nil và có ký tự @
    if let email, let viTri = email.firstIndex(of: "@") {
        let sauAcong = email.index(after: viTri)
        log("Tên miền: \(email[sauAcong...])")
    } else {
        log("Không có email hợp lệ")
    }

    // d) dấu ! ép coi là khác nil, chỉ dùng sau khi đã kiểm tra
    if hoTen != nil {
        log("Độ dài (dùng !): \(hoTen!.count)")
    }
}

// Bài 2
func bai2(_ a: Int, _ b: Int) {
    log("\(a) + \(b) = \(a + b)")
    log("\(a) - \(b) = \(a - b)")
    log("\(a) * \(b) = \(a * b)")
    if b == 0 {
        log("Không thể chia cho 0")
    } else {
        log("\(a) / \(b) = \(a / b)")
        log("\(a) % \(b) = \(a % b)")
    }
}

// Bài 3
func bai3(_ r: Double) {
    if r < 0 {
        log("Bán kính phải không âm")
        return
    }
    let chuVi = 2 * Double.pi * r
    let dienTich = Double.pi * r * r
    log("Chu vi: \(String(format: "%.2f", chuVi))")
    log("Diện tích: \(String(format: "%.2f", dienTich))")
}

// Bài 4
func bai4(_ n: Int) {
    if n < 0 {
        log("N phải không âm")
        return
    }
    var conLai = n
    var tongTo = 0
    for menhGia in [100, 50, 20, 10, 5, 2, 1] {
        let soTo = conLai / menhGia
        if soTo > 0 {
            log("\(menhGia) x \(soTo)")
            tongTo += soTo
            conLai %= menhGia
        }
    }
    log("Tổng số tờ: \(tongTo)")
}

// Bài 5
func bai5(tong: Int, soMon: Int) {
    if soMon <= 0 {
        log("Số môn phải lớn hơn 0")
        return
    }
    let chiaNguyen = tong / soMon
    let trungBinh = Double(tong) / Double(soMon)
    let xepLoai: Character = switch trungBinh {
    case 8.0...: "A"
    case 6.5...: "B"
    default: "C"
    }
    let dat: Bool = trungBinh >= 5.0
    log("Chia nguyên: \(chiaNguyen)")
    log("Trung bình: \(String(format: "%.2f", trungBinh))")
    log("Xếp loại: \(xepLoai)")
    log("Đạt: \(dat)")
}
