import Foundation

// Bài 11
func bai11(_ n: Int) {
    if n < 1 {
        log("n phải là số nguyên dương")
        return
    }
    var ketQua = ""
    for i in 1...n {
        ketQua += "\(i) "
    }
    log(ketQua.trimmingCharacters(in: .whitespaces))
}

// Bài 12
func bai12(_ x: Int, _ y: Int) {
    if y < 0 {
        log("y phải không âm")
        return
    }
    var kq = 1
    for _ in 0..<y {
        kq *= x
    }
    log("Kết quả \(x) mũ \(y) là \(kq)")
}

// Bài 13
func bai13(_ n: Int) {
    var tong = n      // số chai đã uống
    var voChai = n    // số vỏ đang có
    while voChai >= 10 {
        let chaiMoi = voChai / 10 * 3
        tong += chaiMoi
        voChai = voChai % 10 + chaiMoi
    }
    log("n = \(n) -> m = \(tong)")
}

// Bài 14
func bai14() {
    let danhSach = [12, 7, -3, 25, 0, 8, 19]

    // a) forEach
    var chuoi = ""
    danhSach.forEach { chuoi += "\($0) " }
    log("Danh sách: \(chuoi.trimmingCharacters(in: .whitespaces))")

    // b) continue và break
    var tong = 0
    for so in danhSach {
        if so < 0 { continue }
        if so == 0 { break }
        tong += so
    }
    log("Tổng các số dương trước số 0: \(tong)")

    // c) repeat-while
    var k = 0
    var luyThua = 1
    repeat {
        k += 1
        luyThua *= 2
    } while luyThua <= 1000
    log("2^\(k) = \(luyThua)")

    // d) nhãn outer
    outer: for i in 1...9 {
        for j in 1...9 {
            let tich = i * j
            if tich > 30 && tich % 7 == 0 {
                log("Tích đầu tiên > 30 và chia hết cho 7: \(i) x \(j) = \(tich)")
                break outer
            }
        }
    }
}
