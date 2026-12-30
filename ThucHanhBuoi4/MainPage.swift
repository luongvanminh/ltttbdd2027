import SwiftUI

struct MainPage: View {
    // Số thứ tự của mục đang chọn, iPhone tự lưu lại
    @SceneStorage("selectedIndex") private var selectedIndex = 0

    var body: some View {
        NavigationStack {
            // Mỗi Tab là một mục trên thanh dưới, value là số thứ tự của mục đó
            TabView(selection: $selectedIndex) {
                Tab("Home", systemImage: "house.fill", value: 0) {
                    HomeScreen()
                }
                Tab("Category", systemImage: "square.grid.2x2.fill", value: 1) {
                    CategoryScreen()
                }
                Tab("Product", systemImage: "list.bullet", value: 2) {
                    ProductScreen()
                }
            }
            .navigationTitle("List Product")
            .navigationBarTitleDisplayMode(.inline)
        }
        .tint(Color.mainColor)
    }
}

#Preview {
    MainPage()
}
