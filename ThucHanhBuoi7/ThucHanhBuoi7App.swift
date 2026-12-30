import SwiftUI

@main
struct ThucHanhBuoi7App: App {
    // Tạo một lần, mọi màn hình dùng chung
    @State private var categoryViewModel = CategoryViewModel()

    var body: some Scene {
        WindowGroup {
            MainPage()
                .environment(categoryViewModel)
                .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
        }
    }
}
