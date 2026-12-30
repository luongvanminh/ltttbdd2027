import SwiftUI

// Khóa của màn hình đăng ký; isEdit là dữ liệu truyền đi: true nếu mở để sửa thông tin
struct RegisterKey: Hashable {
    var isEdit = false
}

struct AppNavigation: View {
    // Tài khoản hiện tại nằm trong store. Dữ liệu đổi thì các màn hình tự vẽ lại.
    @State private var store = AccountStore()
    @State private var message: String?    // chữ của thông báo, nil là không hiện
    // Các màn hình đang mở phía trên màn hình chính, rỗng nghĩa là đang ở màn hình chính
    @State private var path: [RegisterKey] = []

    var body: some View {
        NavigationStack(path: $path) {
            MainPage(
                account: store.account,
                onRegister: { path.append(RegisterKey()) },
                onEdit: { path.append(RegisterKey(isEdit: true)) },
                onDelete: {
                    Task {
                        await store.delete()
                        message = "Account deleted"
                    }
                }
            )
            .navigationDestination(for: RegisterKey.self) { key in
                RegisterScreen(
                    // Sửa thông tin thì điền sẵn dữ liệu cũ, đăng ký mới thì để trống
                    initial: key.isEdit ? store.account : nil,
                    onSave: { newAccount in
                        Task {
                            guard await store.save(newAccount) else { return }
                            message = "Account saved"
                            path.removeAll()    // ghi xong mới quay lại
                        }
                    }
                )
            }
        }
        .tint(Color.mainColor)
        .task { await store.load() }    // đọc file khi màn hình vừa hiện
        .overlay(alignment: .bottom) {
            ToastView(message: $message)
        }
    }
}

#Preview {
    AppNavigation()
}
