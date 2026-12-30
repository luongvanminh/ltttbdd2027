import SwiftUI

@main
struct ThucHanhBuoi4App: App {
    var body: some Scene {
        WindowGroup {
            MainPage()
                .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
        }
    }
}
