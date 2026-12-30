import SwiftData
import SwiftUI

@main
struct ThucHanhBuoi8App: App {
    var body: some Scene {
        WindowGroup {
            AppRoot()
        }
        // Mở database một lần, dùng chung cho mọi màn hình
        .modelContainer(for: [CategoryModel.self, ProductModel.self, UserModel.self])
    }
}
