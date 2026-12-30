import Foundation

struct Profile {
    var name: String
    var email: String
    var phone: String
}

let sampleProfile = Profile(name: "Lương Văn Minh", email: "minh@example.com", phone: "0901234567")

// Bỏ khoảng trắng thừa ở hai đầu
func trim(_ text: String) -> String {
    text.trimmingCharacters(in: .whitespaces)
}

// Mỗi hàm trả về câu báo lỗi, hoặc nil khi dữ liệu hợp lệ
func nameError(_ name: String) -> String? {
    trim(name).isEmpty ? "Name is required" : nil
}

func emailError(_ email: String) -> String? {
    if trim(email).isEmpty { return "Email is required" }
    let form = #/[^@\s]+@[^@\s]+\.[^@\s]+/#
    return trim(email).wholeMatch(of: form) == nil ? "Use the form name@example.com" : nil
}

func phoneError(_ phone: String) -> String? {
    if phone.isEmpty { return "Phone is required" }
    let isValid = phone.count == 10 && phone.hasPrefix("0")
    return isValid ? nil : "Phone has 10 digits and starts with 0"
}
