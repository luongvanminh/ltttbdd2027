import SwiftUI

struct ContentView: View {
    // Tạo ViewModel một lần, mọi màn hình bên trong dùng chung
    @State private var productViewModel = ProductViewModel()
    @State private var selectedIndex = 0

    var body: some View {
        NavigationStack {
            TabView(selection: $selectedIndex) {
                Tab("Home", systemImage: "house.fill", value: 0) {
                    HomeScreen()
                }
                Tab("Product", systemImage: "list.bullet", value: 1) {
                    ProductList()
                }
                Tab("Cart", systemImage: "bag.fill", value: 2) {
                    ProductCart()
                }
            }
            .navigationTitle("ViewModel")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .topBarTrailing) {
                    // Đọc cart ngay tại ContentView
                    CartAction(count: productViewModel.cart.count) {
                        selectedIndex = 2
                    }
                }
            }
        }
        .environment(productViewModel)
        .tint(Color.selectedColor)
    }
}

struct CartAction: View {
    let count: Int
    let onClick: () -> Void

    var body: some View {
        Button(action: onClick) {
            VStack(spacing: 0) {
                CartCounter(count: String(count))
                Image(systemName: "bag.fill")
            }
        }
        .accessibilityLabel("Cart")
    }
}

#Preview {
    ContentView()
}
