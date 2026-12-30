import Foundation
import Observation
import SwiftData

@Observable
final class AuthViewModel {
    private(set) var user: UserModel?        // nil: chưa đăng nhập
    private(set) var isChecking = true       // đang chuẩn bị lúc mở ứng dụng
    private(set) var isLoading = false       // đang kiểm tra mật khẩu
    var message: String?                     // lỗi hiện trên màn hình

    // Gọi một lần khi ứng dụng mở
    func start(in context: ModelContext) async {
        guard isChecking else { return }
        await AdminSeeder.createDefaultAdmin(in: context)
        if let username = SessionManager.currentUser() {
            user = UserStore.find(username, in: context)
        }
        isChecking = false
    }

    // role: vai trò chọn ở màn hình đăng nhập
    func login(
        _ username: String, _ password: String, role: UserRole, in context: ModelContext
    ) async {
        let name = username.trimmingCharacters(in: .whitespaces).lowercased()
        guard !name.isEmpty, !password.isEmpty else {
            message = "Please enter username and password"
            return
        }
        isLoading = true
        defer { isLoading = false }
        // Đúng mật khẩu nhưng chọn sai vai trò thì cũng không cho vào
        guard let found = await UserStore.login(name, password, in: context),
              found.role == role.rawValue
        else {
            message = "Wrong username, password or role"
            return
        }
        open(found)
    }

    func register(_ input: RegisterForm, in context: ModelContext) async {
        var form = input
        form.clean()
        if let error = form.firstError() {
            message = error
            return
        }
        isLoading = true
        defer { isLoading = false }
        // Tài khoản đăng ký ở ứng dụng luôn là người dùng thường
        guard let created = await UserStore.create(form, role: .user, in: context) else {
            message = "Username already exists"
            return
        }
        Notifier.registered(created)    // thông báo đăng ký thành công
        open(created)
    }

    func logout() {
        SessionManager.clear()
        message = nil
        user = nil
    }

    private func open(_ found: UserModel) {
        SessionManager.save(found.username)
        message = nil
        user = found
    }
}
