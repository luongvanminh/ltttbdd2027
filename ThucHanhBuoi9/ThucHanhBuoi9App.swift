import SwiftData
import SwiftUI

@main
struct ThucHanhBuoi9App: App {
    var body: some Scene {
        WindowGroup {
            AppRoot()
        }
        // Mở database một lần, dùng chung cho mọi màn hình
        .modelContainer(for: [
            UserModel.self, CategoryModel.self, ProductModel.self, ProductImageModel.self,
            RatingModel.self, CartItemModel.self, OrderModel.self, OrderItemModel.self
        ])
    }
}
