import Foundation

// Bài 22
func bai22() {
    let diem = [7.5, 9.0, 4.0, 8.5, 9.0, 6.0, 4.0]

    // a) thống kê
    let cao = diem.max() ?? 0
    let thap = diem.min() ?? 0
    let tb = String(format: "%.2f", diem.reduce(0, +) / Double(diem.count))
    log("Số điểm: \(diem.count), cao nhất: \(cao), thấp nhất: \(thap), trung bình: \(tb)")

    // b) lọc
    let tuNamTroLen = diem.filter { $0 >= 5 }
    log("Điểm >= 5: \(tuNamTroLen)")

    // c) biến đổi từng phần tử
    let congThem = diem.map { min($0 + 0.5, 10) }
    log("Cộng 0.5 (tối đa 10): \(congThem)")

    // d) bỏ trùng (Set không giữ thứ tự nên sắp lại) và kiểm tra có trong danh sách
    log("Điểm khác nhau: \(Set(diem).sorted())")
    log("Có điểm 10: \(diem.contains(10))")

    // e) sắp giảm dần
    log("Giảm dần: \(diem.sorted(by: >))")

    // danh sách thay đổi được
    var ds = diem
    ds.append(10)
    if let viTri = ds.firstIndex(of: 4) {
        ds.remove(at: viTri)
    }
    log("Sau khi thêm 10.0 và xóa một điểm 4.0: \(ds)")
}

// Bài 23
func bai23() {
    // a) đếm số lần xuất hiện của mỗi từ
    let cau = "to be or not to be"
    var dem: [String: Int] = [:]
    for tu in cau.split(separator: " ") {
        dem[String(tu), default: 0] += 1
    }
    log("Số từ khác nhau: \(dem.count)")

    // Dictionary không giữ thứ tự nên sắp theo khóa trước khi in
    let daSap = dem.sorted { $0.key < $1.key }
    for (tu, soLan) in daSap {
        log("\(tu): \(soLan)")
    }

    // b) từ xuất hiện nhiều nhất
    if let nhieuNhat = daSap.max(by: { $0.value < $1.value }) {
        log("Nhiều nhất: \(nhieuNhat.key) (\(nhieuNhat.value) lần)")
    }

    // c) tra từ điển
    let tuDien = ["hello": "xin chào", "book": "sách"]
    for tu in ["book", "pen"] {
        let nghia = tuDien[tu] ?? "không có trong từ điển"
        log("\(tu) = \(nghia)")
    }
}

// Bài 24
struct HocSinh {
    let ten: String
    let lop: String
    var diem: Double
}

func bai24() {
    let ds = [
        HocSinh(ten: "An", lop: "10A1", diem: 8.5),
        HocSinh(ten: "Bình", lop: "10A2", diem: 4.5),
        HocSinh(ten: "Chi", lop: "10A1", diem: 9.0),
        HocSinh(ten: "Dũng", lop: "10A2", diem: 6.0),
        HocSinh(ten: "Em", lop: "10A1", diem: 5.5)
    ]

    // a) tên các học sinh đạt
    let tenDat = ds.filter { $0.diem >= 5 }.map { $0.ten }
    log("Đạt (>= 5): \(tenDat.joined(separator: ", "))")

    // b) lớp 10A1 giảm dần theo điểm
    let lop10A1 = ds.filter { $0.lop == "10A1" }.sorted { $0.diem > $1.diem }
    let tenVaDiem = lop10A1.map { "\($0.ten) (\($0.diem))" }
    log("10A1 giảm dần: \(tenVaDiem.joined(separator: ", "))")

    // c) điểm trung bình lớp 10A2
    let diem10A2 = ds.filter { $0.lop == "10A2" }.map { $0.diem }
    let tb10A2 = diem10A2.reduce(0, +) / Double(diem10A2.count)
    log("Điểm TB lớp 10A2: \(String(format: "%.2f", tb10A2))")

    // d) điểm cao nhất
    if let gioiNhat = ds.max(by: { $0.diem < $1.diem }) {
        log("Điểm cao nhất: \(gioiNhat.ten)")
    }

    // e) có ai dưới 5 điểm không
    log("Có học sinh dưới 5: \(ds.contains { $0.diem < 5 })")

    // f) tìm một học sinh và cộng điểm
    if var dung = ds.first(where: { $0.ten == "Dũng" }) {
        log("Tìm thấy \(dung.ten), điểm: \(dung.diem)")
        dung.diem += 1
        log("Sau khi cộng điểm: \(dung.diem)")
    }
}
