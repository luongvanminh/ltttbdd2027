import SwiftUI

// Khu quản trị: bốn mục ở thanh dưới
struct AdminMainPage: View {
    let user: UserModel

    var body: some View {
        TabView {
            Tab("Home", systemImage: "house.fill") {
                AdminHomeScreen(user: user)
            }
            Tab("Category", systemImage: "square.grid.2x2.fill") {
                AdminCategoryList()
            }
            Tab("Product", systemImage: "bag.fill") {
                AdminProductList()
            }
            Tab("User", systemImage: "person.fill") {
                AccountScreen(user: user)
            }
        }
        .tint(.orange)    // màu nhấn riêng để phân biệt với khu người dùng
    }
}
