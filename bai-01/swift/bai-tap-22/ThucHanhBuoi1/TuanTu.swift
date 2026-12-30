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
