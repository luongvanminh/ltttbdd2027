import Foundation
import SwiftData

// Tài khoản quản trị mặc định, tự tạo khi ứng dụng mở lần đầu
//     Tên đăng nhập: admin
//     Mật khẩu:      abCD12@%
// Ghi mật khẩu trong code chỉ dùng cho bài thực hành
enum AdminSeeder {
    private static let username = "admin"
    private static let password = "abCD12@%"

    static func createDefaultAdmin(in context: ModelContext) async {
        // Đã có tài khoản này thì thôi
        guard UserStore.find(username, in: context) == nil else { return }
        let form = RegisterForm(
            username: username, password: password, fullName: "Administrator", gender: "Other"
        )
        _ = await UserStore.create(form, role: .admin, in: context)
    }
}
