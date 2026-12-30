import SwiftData
import SwiftUI
import UserNotifications

@main
struct ThucHanhBuoi9App: App {
    init() {
        // Báo cho iPhone biết ai nhận việc về thông báo
        UNUserNotificationCenter.current().delegate = NotificationRouter.shared
    }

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
