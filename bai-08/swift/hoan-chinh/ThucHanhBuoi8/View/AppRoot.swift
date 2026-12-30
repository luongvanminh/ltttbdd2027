import SwiftUI

struct AppRoot: View {
    @State private var auth = AuthViewModel()

    var body: some View {
        Group {
            if auth.username == nil {
                LoginScreen()
            } else {
                ContentView()
            }
        }
        .environment(auth)               // mọi màn hình bên trong đều dùng được auth
        .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
    }
}
