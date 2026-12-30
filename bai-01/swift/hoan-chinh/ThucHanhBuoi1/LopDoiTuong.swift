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

// Bài 19
enum CauHinh {
    static let tenTruong = "HUFLIT"
    static var diemDat = 5.0
}

class SinhVien {
    static var soLuong = 0

    let ten: String
    let diem: Double
    var lop: String?    // chưa gán thì là nil

    init(ten: String, diem: Double) {
        self.ten = ten
        self.diem = diem
        SinhVien.soLuong += 1
    }

    func daDat() -> Bool {
        diem >= CauHinh.diemDat
    }

    static func taoMacDinh(_ ten: String) -> SinhVien {
        SinhVien(ten: ten, diem: 0)
    }
}

func bai19() {
    let s1 = SinhVien(ten: "An", diem: 8.0)
    let s2 = SinhVien(ten: "Bình", diem: 4.5)
    let s3 = SinhVien.taoMacDinh("Chi")
    log("Số sinh viên: \(SinhVien.soLuong)")
    log("Mặc định: \(s3.ten), \(s3.diem)")
    log("\(s1.ten) đạt: \(s1.daDat())")
    log("\(s2.ten) đạt: \(s2.daDat())")

    CauHinh.diemDat = 4.0
    log("\(s2.ten) đạt (ngưỡng \(CauHinh.diemDat)): \(s2.daDat())")
    log("Trường: \(CauHinh.tenTruong)")

    let truocKhiGan = s1.lop ?? "chưa gán"
    log("Lớp: \(truocKhiGan)")
    s1.lop = "22DTH1"
    let sauKhiGan = s1.lop ?? "chưa gán"
    log("Lớp: \(sauKhiGan)")
}

// Bài 20
class HinhHoc {
    let ten: String

    init(ten: String) {
        self.ten = ten
    }

    func dienTich() -> Double {
        0
    }

    func moTa() -> String {
        "\(ten) có diện tích \(String(format: "%.2f", dienTich()))"
    }
}

class HinhChuNhat: HinhHoc {
    let dai: Double
    let rong: Double

    init(dai: Double, rong: Double) {
        self.dai = dai
        self.rong = rong
        super.init(ten: "Hình chữ nhật")
    }

    override func dienTich() -> Double {
        dai * rong
    }
}

class HinhTron: HinhHoc {
    let r: Double

    init(r: Double) {
        self.r = r
        super.init(ten: "Hình tròn")
    }

    override func dienTich() -> Double {
        Double.pi * r * r
    }
}

func bai20() {
    let danhSach = [HinhChuNhat(dai: 4, rong: 3), HinhTron(r: 2), HinhHoc(ten: "Hình chưa xác định")]
    for hinh in danhSach {
        log(hinh.moTa())
    }
}
