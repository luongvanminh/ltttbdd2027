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

// Bài 8
func bai8(_ thang: Int) {
    let ten: String? = switch thang {
    case 1: "January"
    case 2: "February"
    case 3: "March"
    case 4: "April"
    case 5: "May"
    case 6: "June"
    case 7: "July"
    case 8: "August"
    case 9: "September"
    case 10: "October"
    case 11: "November"
    case 12: "December"
    default: nil
    }
    if let ten {
        log("Tháng \(thang): \(ten)")
    } else {
        log("Số \(thang) không thuộc đoạn [1, 12]")
    }
}

// Bài 9
func bai9(_ n: Int) {
    let ketQua = switch n {
    case ..<0, 101...: "n không thuộc [0, 100]"
    case ...25: "n thuộc [0, 25]"
    case ...50: "n thuộc (25, 50]"
    case ...75: "n thuộc (50, 75]"
    default: "n thuộc (75, 100]"
    }
    log(ketQua)
}

// Bài 10
func bai10(_ a: Double, _ b: Double, _ c: Double) {
    if a == 0 {
        if b != 0 {
            log("Phương trình bậc nhất có nghiệm x: \(-c / b)")
        } else if c == 0 {
            log("Phương trình có vô số nghiệm")
        } else {
            log("Phương trình vô nghiệm")
        }
        return
    }

    let delta = b * b - 4 * a * c
    if delta < 0 {
        log("Phương trình vô nghiệm")
    } else if delta == 0 {
        log("Phương trình có nghiệm kép x = \(-b / (2 * a))")
    } else {
        let can = delta.squareRoot()
        log("Phương trình có hai nghiệm phân biệt")
        log("x1 = \((-b + can) / (2 * a))")
        log("x2 = \((-b - can) / (2 * a))")
    }
}
