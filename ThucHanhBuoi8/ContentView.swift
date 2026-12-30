import SwiftUI

struct ContentView: View {
    var body: some View {
        TabView {
            Tab("Home", systemImage: "house.fill") {
                HomeScreen()
            }
            Tab("Category", systemImage: "square.grid.2x2.fill") {
                CategoryList()
            }
            Tab("Product", systemImage: "list.bullet") {
                ProductList()
            }
        }
        .preferredColorScheme(.light)    // luôn dùng màu sáng, kể cả khi máy ở chế độ tối
    }
}

#Preview {
    ContentView()
        .modelContainer(for: CategoryModel.self, inMemory: true)    // database tạm cho Preview
}
