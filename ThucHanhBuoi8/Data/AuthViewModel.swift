import Foundation
import Observation
import SwiftData

@MainActor
@Observable
final class AuthViewModel {
    private(set) var username = SessionManager.currentUser()    // nil: chưa đăng nhập
    private(set) var isLoading = false
    var message: String?

    func login(_ username: String, _ password: String, in context: ModelContext) async {
        let name = clean(username)
        guard !name.isEmpty, !password.isEmpty else {
            message = "Please enter username and password"
            return
        }
        start()
        defer { isLoading = false }
        guard let user = find(name, in: context),
              await PasswordHasher.hash(password, salt: user.salt) == user.passwordHash
        else {
            message = "Wrong username or password"
            return
        }
        finish(name)
    }

    func register(
        _ username: String, _ password: String, _ confirm: String, in context: ModelContext
    ) async {
        let name = clean(username)
        if name.count < 3 {
            message = "Username must have at least 3 characters"
        } else if password.count < 6 {
            message = "Password must have at least 6 characters"
        } else if password != confirm {
            message = "Passwords do not match"
        } else if find(name, in: context) != nil {
            message = "Username already exists"
        } else {
            start()
            defer { isLoading = false }
            let salt = PasswordHasher.newSalt()
            let hash = await PasswordHasher.hash(password, salt: salt)
            context.insert(UserModel(username: name, salt: salt, passwordHash: hash))
            finish(name)
        }
    }

    func logout() {
        SessionManager.clear()
        message = nil
        username = nil
    }

    // Bỏ dấu cách thừa, đổi sang chữ thường: MinhLV và minhlv là một người
    private func clean(_ username: String) -> String {
        username.trimmingCharacters(in: .whitespaces).lowercased()
    }

    private func find(_ name: String, in context: ModelContext) -> UserModel? {
        let descriptor = FetchDescriptor<UserModel>(
            predicate: #Predicate { $0.username == name }
        )
        return try? context.fetch(descriptor).first
    }

    private func start() {
        isLoading = true
        message = nil
    }

    private func finish(_ name: String) {
        SessionManager.save(name)
        username = name
    }
}
