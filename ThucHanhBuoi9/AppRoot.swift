import SwiftData
import SwiftUI

struct AppRoot: View {
    @State private var auth = AuthViewModel()
    @State private var router = NotificationRouter.shared
    @Environment(\.modelContext) private var context

    var body: some View {
        Group {
            if auth.isChecking {
                ProgressView()
            } else if let user = auth.user {
                // Mở đúng khu theo vai trò của tài khoản
                Group {
                    if user.isAdmin {
                        AdminMainPage(user: user)
                    } else {
                        MainPage(user: user)
                    }
                }
                // Bấm vào thông báo đơn hàng thì mở đơn đó
                .sheet(item: $router.openedOrder) { opened in
                    OpenedOrderScreen(number: opened.id, user: user)
                }
            } else {
                LoginScreen()
            }
        }
        .animation(.default, value: auth.user)    // mờ dần khi đăng nhập, đăng xuất
        .environment(auth)               // mọi màn hình bên trong đều dùng được auth
        .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
        .task {
            await auth.start(in: context)
            await Notifier.askPermission()    // xin quyền hiện thông báo
        }
    }
}
