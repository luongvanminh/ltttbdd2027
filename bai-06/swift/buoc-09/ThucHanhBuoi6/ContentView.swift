import SwiftUI

struct ContentView: View {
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
                    // Bấm biểu tượng giỏ hàng để chuyển sang Cart
                    CartAction {
                        selectedIndex = 2
                    }
                }
            }
        }
        .tint(Color.selectedColor)
    }
}

struct CartAction: View {
    let onClick: () -> Void

    var body: some View {
        Button(action: onClick) {
            VStack(spacing: 0) {
                Image(systemName: "bag.fill")
            }
        }
        .accessibilityLabel("Cart")
    }
}

#Preview {
    ContentView()
}
