import SwiftUI

struct MainPage: View {
    // Nhớ mục đang chọn, mở lại ứng dụng vẫn còn
    @SceneStorage("selectedIndex") private var selectedIndex = 0

    var body: some View {
        TabView(selection: $selectedIndex) {
            Tab("Home", systemImage: "house.fill", value: 0) {
                HomeScreen()
            }
            Tab("Category", systemImage: "square.grid.2x2.fill", value: 1) {
                CategoryList()
            }
            Tab("Product", systemImage: "list.bullet", value: 2) {
                ProductList()
            }
        }
        .tint(Color(red: 0.04, green: 0.03, blue: 0.91))    // màu của mục đang chọn
    }
}

#Preview {
    MainPage()
        .environment(CategoryViewModel())
        .environment(ProductViewModel())
        .environment(AuthViewModel())
}
