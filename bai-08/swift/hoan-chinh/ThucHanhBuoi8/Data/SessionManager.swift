import Foundation

// Nhớ người đang đăng nhập để lần sau mở ứng dụng không phải đăng nhập lại
enum SessionManager {
    private static let key = "username"

    static func save(_ username: String) {
        UserDefaults.standard.set(username, forKey: key)
    }

    static func currentUser() -> String? {
        UserDefaults.standard.string(forKey: key)
    }

    static func clear() {
        UserDefaults.standard.removeObject(forKey: key)
    }
}
