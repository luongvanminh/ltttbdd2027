import SwiftUI

@main
struct ThucHanhBuoi4App: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
                .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
        }
    }
}
