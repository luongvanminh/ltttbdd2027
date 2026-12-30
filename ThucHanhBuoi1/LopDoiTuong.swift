import Foundation

// Bài 18
class TaiKhoan {
    let chuTaiKhoan: String
    private var soDu: Int

    init(_ chuTaiKhoan: String, soDuBanDau: Int = 0) {
        self.chuTaiKhoan = chuTaiKhoan
        self.soDu = soDuBanDau
        log("Tạo tài khoản cho \(chuTaiKhoan)")
    }

    var laVip: Bool {
        soDu >= 1_000_000
    }

    func nap(_ soTien: Int) {
        if soTien <= 0 {
            log("Số tiền nạp phải lớn hơn 0")
            return
        }
        soDu += soTien
        log("Nạp \(soTien), số dư: \(soDu)")
    }

    @discardableResult    // cho phép gọi mà không dùng kết quả trả về
    func rut(_ soTien: Int) -> Bool {
        if soTien <= 0 || soTien > soDu {
            log("Không thể rút \(soTien) (số dư: \(soDu))")
            return false
        }
        soDu -= soTien
        log("Rút \(soTien), số dư: \(soDu)")
        return true
    }
}

func bai18() {
    let minh = TaiKhoan("Minh")
    minh.nap(500000)
    minh.rut(700000)
    minh.rut(200000)
    log("Minh là VIP: \(minh.laVip)")

    let binh = TaiKhoan("Bình", soDuBanDau: 2_000_000)
    log("Bình là VIP: \(binh.laVip)")
    // binh.soDu = 0   // Lỗi biên dịch: soDu là private
}

// Bài 21
struct ToaDo: Hashable {
    var x: Int
    var y: Int
}

func bai21() {
    let a = ToaDo(x: 3, y: 4)
    var b = a    // gán struct là tạo bản sao
    b.y = 10
    log("a = \(a)")
    log("b = \(b)")

    // so sánh theo nội dung
    log("a == ToaDo(3, 4): \(a == ToaDo(x: 3, y: 4))")
    log("a == b: \(a == b)")

    // căn bậc hai cần số thực nên đổi sang Double trước
    let tong = Double(a.x * a.x + a.y * a.y)
    log("Khoảng cách đến gốc: \(tong.squareRoot())")

    // Set bỏ phần tử trùng
    let tapHop: Set = [a, ToaDo(x: 3, y: 4), b]
    log("Số phần tử trong Set: \(tapHop.count)")
}
