import SwiftUI

// Bài 25
func bai25(_ n: Int) {
    if n < 2 {
        log("Không có số chẵn nào từ 1 đến \(n)")
        return
    }
    var ketQua = ""
    for i in stride(from: 2, through: n, by: 2) {
        ketQua += "\(i) "
    }
    log(ketQua.trimmingCharacters(in: .whitespaces))
}

struct Bai25Screen: View {
    @State private var hienHopThoai = false

    var body: some View {
        InputForm(labels: ["Nhập số nguyên dương n"]) { v in
            if let n = Int(v[0]), n >= 1 {
                bai25(n)
            } else {
                hienHopThoai = true
            }
        }
        .alert("Thông báo", isPresented: $hienHopThoai) {
            Button("Nhập lại") { }
        } message: {
            Text("Vui lòng nhập số nguyên dương!!!")
        }
    }
}

// Bài 26
func laSoNguyenTo(_ n: Int) -> Bool {
    if n < 2 { return false }
    var i = 2
    while i * i <= n {
        if n % i == 0 { return false }
        i += 1
    }
    return true
}

struct Bai26Screen: View {
    @State private var hienHopThoai = false
    @State private var noiDung = ""

    var body: some View {
        InputForm(labels: ["Nhập số nguyên dương n"]) { v in
            if let n = Int(v[0]), n >= 1 {
                noiDung = laSoNguyenTo(n) ? "\(n) là số nguyên tố" : "\(n) không là số nguyên tố"
            } else {
                noiDung = "Vui lòng nhập số nguyên dương!!!"
            }
            hienHopThoai = true
        }
        .alert("Thông báo", isPresented: $hienHopThoai) {
            Button("OK") { }
        } message: {
            Text(noiDung)
        }
    }
}

// Bài 27
struct SanPham {
    let ma: Int
    let ten: String
    let gia: Int
}

let danhSachSanPham = [
    SanPham(ma: 1, ten: "Áo thun Nike nam", gia: 650000),
    SanPham(ma: 2, ten: "Quần short Adidas nam", gia: 750000),
    SanPham(ma: 3, ten: "Vớ thể thao Puma", gia: 150000),
    SanPham(ma: 4, ten: "Mũ lưỡi trai Nike", gia: 450000),
    SanPham(ma: 5, ten: "Giày chạy bộ Adidas nữ", gia: 2700000)
]

func tinhTien(_ soLuong: [Int]) -> Int {
    var tong = 0
    for (i, sp) in danhSachSanPham.enumerated() {
        tong += sp.gia * soLuong[i]
    }
    return tong
}

struct Bai27Screen: View {
    @State private var soLuong = Array(repeating: "", count: danhSachSanPham.count)
    @State private var hienTong = false
    @State private var tongTien = 0
    @State private var daXong = false

    var body: some View {
        if daXong {
            VStack(spacing: 16) {
                Text("Cảm ơn bạn đã mua hàng!")
                    .font(.headline)
                Button("Mua đơn khác") {
                    datLai()
                    daXong = false
                }
            }
        } else {
            VStack(alignment: .leading, spacing: 12) {
                Text("Nhập số lượng mua")
                    .font(.title3.bold())
                ForEach(danhSachSanPham.indices, id: \.self) { i in
                    HStack {
                        VStack(alignment: .leading) {
                            Text(danhSachSanPham[i].ten)
                            Text(String(danhSachSanPham[i].gia) + " VNĐ")
                                .foregroundStyle(.secondary)
                        }
                        Spacer()
                        TextField("0", text: $soLuong[i])
                            .textFieldStyle(.roundedBorder)
                            .keyboardType(.numberPad)
                            .frame(width: 70)
                    }
                }
                Button("Tính tiền") {
                    tongTien = tinhTien(soLuong.map { max(Int($0) ?? 0, 0) })
                    log("Tổng tiền: \(tongTien)")
                    hienTong = true
                }
                .buttonStyle(.borderedProminent)
                Spacer()
            }
            .padding(16)
            .alert("Tổng số tiền", isPresented: $hienTong) {
                Button("Yes") { datLai() }
                Button("No") { daXong = true }
            } message: {
                Text("Tổng số tiền: \(String(tongTien)) VNĐ\nBạn có muốn đặt hàng tiếp không?")
            }
        }
    }

    // đặt hàng lại từ đầu
    private func datLai() {
        soLuong = Array(repeating: "", count: danhSachSanPham.count)
    }
}
