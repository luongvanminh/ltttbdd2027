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
