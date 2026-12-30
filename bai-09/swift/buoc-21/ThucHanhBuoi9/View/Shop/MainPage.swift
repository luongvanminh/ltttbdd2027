import SwiftUI

// Khu người dùng: bốn mục ở thanh dưới
struct MainPage: View {
    let user: UserModel

    var body: some View {
        TabView {
            Tab("Home", systemImage: "house.fill") {
                HomeScreen(user: user)
            }
            Tab("Category", systemImage: "square.grid.2x2.fill") {
                ComingSoon(title: "Category List")
            }
            Tab("Product", systemImage: "bag.fill") {
                ComingSoon(title: "Product List")
            }
            Tab("User", systemImage: "person.fill") {
                AccountScreen(user: user)
            }
        }
    }
}
