import Foundation

// Bài 7
func bai7(_ n: Int) {
    let dau = switch n {
    case ..<0: "\(n) là số âm"
    case 1...: "\(n) là số dương"
    default: "\(n) không âm cũng không dương"
    }
    log(dau)

    let chanLe = n % 2 == 0 ? "số chẵn" : "số lẻ"
    log("\(n) là \(chanLe)")
}
