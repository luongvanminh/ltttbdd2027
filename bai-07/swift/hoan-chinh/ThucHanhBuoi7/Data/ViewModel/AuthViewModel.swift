import Foundation
import Observation

@MainActor
@Observable
final class AuthViewModel {
    private(set) var user = SessionManager.currentUser()    // nil: chưa đăng nhập
    private(set) var isLoading = false
    private(set) var message: String?                       // thông báo lỗi

    private let database = DatabaseService.instance

    func login(username: String, password: String) {
        let name = username.trimmingCharacters(in: .whitespaces)
        if name.isEmpty || password.isEmpty {
            message = "Please enter username and password"
            return
        }
        authenticate(errorMessage: "Wrong username or password") {
            await self.database.login(username: name, password: password)
        }
    }

    func register(username: String, password: String, confirm: String) {
        let name = username.trimmingCharacters(in: .whitespaces)
        if name.count < 3 {
            message = "Username must have at least 3 characters"
        } else if password.count < 6 {
            message = "Password must have at least 6 characters"
        } else if password != confirm {
            message = "Passwords do not match"
        } else {
            authenticate(errorMessage: "Username already exists") {
                await self.database.register(username: name, password: password)
            }
        }
    }

    func logout() {
        SessionManager.clear()
        message = nil
        user = nil
    }

    func clearMessage() {
        message = nil
    }

    // Phần chung của đăng nhập và đăng ký, action là việc cần chạy
    private func authenticate(errorMessage: String, action: @escaping () async -> UserModel?) {
        if isLoading { return }
        isLoading = true
        message = nil
        Task {
            if let result = await action() {
                SessionManager.save(result)
                user = result
            } else {
                message = errorMessage
            }
            isLoading = false
        }
    }
}
