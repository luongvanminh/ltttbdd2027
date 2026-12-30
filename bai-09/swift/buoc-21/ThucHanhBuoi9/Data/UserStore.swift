import Foundation
import SwiftData

// Nơi duy nhất đọc và ghi bảng tài khoản
enum UserStore {
    static func find(_ username: String, in context: ModelContext) -> UserModel? {
        let descriptor = FetchDescriptor<UserModel>(
            predicate: #Predicate { $0.username == username }
        )
        return try? context.fetch(descriptor).first
    }

    // Trả về nil nếu tên đăng nhập đã có
    static func create(
        _ form: RegisterForm, role: UserRole, in context: ModelContext
    ) async -> UserModel? {
        let salt = PasswordHasher.newSalt()
        let hash = await PasswordHasher.hash(form.password, salt: salt)
        guard find(form.username, in: context) == nil else { return nil }
        let user = UserModel(form: form, salt: salt, passwordHash: hash, role: role)
        context.insert(user)
        try? context.save()
        return user
    }

    // Trả về nil nếu sai tên hoặc sai mật khẩu
    static func login(
        _ username: String, _ password: String, in context: ModelContext
    ) async -> UserModel? {
        guard let user = find(username, in: context) else { return nil }
        let hash = await PasswordHasher.hash(password, salt: user.salt)
        return hash == user.passwordHash ? user : nil
    }
}
