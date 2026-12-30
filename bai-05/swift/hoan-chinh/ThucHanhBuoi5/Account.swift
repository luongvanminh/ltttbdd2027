import Foundation

// Thông tin tài khoản (không lưu mật khẩu)
struct Account: Codable {
    var fullName: String
    var gender: String
    var birthDate: Date
    var email: String
    var phone: String
    var address: String
}

// Ba giá trị giới tính, dùng cho biểu mẫu và để chọn ảnh đại diện
let genders = ["Male", "Female", "Other"]

// Đổi ngày thành chuỗi ngày/tháng/năm
func formatDate(_ date: Date) -> String {
    let formatter = DateFormatter()
    formatter.locale = Locale(identifier: "en_US_POSIX")
    formatter.dateFormat = "dd/MM/yyyy"
    return formatter.string(from: date)
}
