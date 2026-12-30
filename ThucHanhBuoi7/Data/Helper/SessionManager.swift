import Foundation

// Nhớ ai đang đăng nhập, mở lại ứng dụng không phải nhập lại
nonisolated enum SessionManager {
    static func save(_ user: UserModel) {
        UserDefaults.standard.set(user.id, forKey: "userId")
        UserDefaults.standard.set(user.username, forKey: "username")
    }

    static func currentUser() -> UserModel? {
        guard let username = UserDefaults.standard.string(forKey: "username") else { return nil }
        return UserModel(id: UserDefaults.standard.integer(forKey: "userId"), username: username)
    }

    static func clear() {
        UserDefaults.standard.removeObject(forKey: "userId")
        UserDefaults.standard.removeObject(forKey: "username")
    }
}
