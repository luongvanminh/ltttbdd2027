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
