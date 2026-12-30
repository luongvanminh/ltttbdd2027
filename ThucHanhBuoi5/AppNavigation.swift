import SwiftUI

// Khóa của màn hình đăng ký; isEdit là dữ liệu truyền đi: true nếu mở để sửa thông tin
struct RegisterKey: Hashable {
    var isEdit = false
}

struct AppNavigation: View {
    // Tài khoản hiện tại đặt ở đây để mọi màn hình dùng chung (state hoisting).
    // Bước này mới giữ trong bộ nhớ, tắt ứng dụng là mất.
    @State private var account: Account?
    // Các màn hình đang mở phía trên màn hình chính, rỗng nghĩa là đang ở màn hình chính
    @State private var path: [RegisterKey] = []

    var body: some View {
        NavigationStack(path: $path) {
            MainPage(
                account: account,
                onRegister: { path.append(RegisterKey()) },
                onEdit: { path.append(RegisterKey(isEdit: true)) },
                onDelete: { account = nil }
            )
            .navigationDestination(for: RegisterKey.self) { key in
                RegisterScreen(
                    // Sửa thông tin thì điền sẵn dữ liệu cũ, đăng ký mới thì để trống
                    initial: key.isEdit ? account : nil,
                    onSave: { newAccount in
                        account = newAccount
                        path.removeLast()    // lưu xong thì quay lại
                    }
                )
            }
        }
        .tint(Color.mainColor)
    }
}

#Preview {
    AppNavigation()
}
