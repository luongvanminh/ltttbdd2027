import SwiftUI

@main
struct ThucHanhBuoi7App: App {
    // Tạo một lần, mọi màn hình dùng chung
    @State private var categoryViewModel = CategoryViewModel()
    @State private var productViewModel = ProductViewModel()
    @State private var authViewModel = AuthViewModel()

    var body: some Scene {
        WindowGroup {
            AppRoot()
                .environment(categoryViewModel)
                .environment(productViewModel)
                .environment(authViewModel)
                .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
        }
    }
}
