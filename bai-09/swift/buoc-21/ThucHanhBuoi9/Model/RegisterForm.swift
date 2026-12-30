import Foundation

// Dữ liệu nhập ở màn hình đăng ký
struct RegisterForm {
    var username = ""
    var password = ""
    var confirm = ""
    var fullName = ""
    var gender = "Male"
    var birthDate: Date?
    var email = ""
    var phone = ""
    var address = ""

    // Bỏ dấu cách thừa ở hai đầu các ô
    mutating func clean() {
        username = username.trimmingCharacters(in: .whitespaces).lowercased()
        fullName = fullName.trimmingCharacters(in: .whitespaces)
        email = email.trimmingCharacters(in: .whitespaces)
        phone = phone.trimmingCharacters(in: .whitespaces)
        address = address.trimmingCharacters(in: .whitespaces)
    }

    // Trả về lỗi đầu tiên, nil nếu dữ liệu hợp lệ
    func firstError() -> String? {
        if username.count < 3 || username.contains(" ") {
            return "Username must have at least 3 characters and no spaces"
        }
        if password.count < 6 {
            return "Password must have at least 6 characters"
        }
        if password != confirm {
            return "Passwords do not match"
        }
        if fullName.isEmpty {
            return "Please enter your full name"
        }
        guard let birthDate else {
            return "Please select your date of birth"
        }
        if Calendar.current.startOfDay(for: birthDate) >= Calendar.current.startOfDay(for: .now) {
            return "Date of birth must be in the past"
        }
        if email.wholeMatch(of: #/[^@\s]+@[^@\s]+\.[^@\s]+/#) == nil {
            return "Invalid email"
        }
        if phone.wholeMatch(of: #/0[0-9]{9}/#) == nil {
            return "Phone number must have 10 digits and start with 0"
        }
        if address.isEmpty {
            return "Please enter your address"
        }
        return nil
    }
}
