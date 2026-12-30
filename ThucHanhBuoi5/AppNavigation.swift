import SwiftUI

// Khóa của màn hình đăng ký; isEdit là dữ liệu truyền đi: true nếu mở để sửa thông tin
struct RegisterKey: Hashable {
    var isEdit = false
}

struct AppNavigation: View {
    private let store = AccountStore()
    // Tài khoản hiện tại đặt ở đây để mọi màn hình dùng chung (state hoisting).
    // Mở ứng dụng: đọc từ UserDefaults. Lưu hoặc xóa: cập nhật cả hai nơi.
    @State private var account = AccountStore().load()
    @State private var message: String?    // chữ của thông báo, nil là không hiện
    // Các màn hình đang mở phía trên màn hình chính, rỗng nghĩa là đang ở màn hình chính
    @State private var path: [RegisterKey] = []

    var body: some View {
        NavigationStack(path: $path) {
            MainPage(
                account: account,
                onRegister: { path.append(RegisterKey()) },
                onEdit: { path.append(RegisterKey(isEdit: true)) },
                onDelete: {
                    store.delete()
                    account = nil
                    message = "Account deleted"
                }
            )
            .navigationDestination(for: RegisterKey.self) { key in
                RegisterScreen(
                    // Sửa thông tin thì điền sẵn dữ liệu cũ, đăng ký mới thì để trống
                    initial: key.isEdit ? account : nil,
                    onSave: { newAccount in
                        store.save(newAccount)
                        account = newAccount
                        message = "Account saved"
                        path.removeLast()    // lưu xong thì quay lại
                    }
                )
            }
        }
        .tint(Color.mainColor)
        .overlay(alignment: .bottom) {
            ToastView(message: $message)
        }
    }
}

#Preview {
    AppNavigation()
}
