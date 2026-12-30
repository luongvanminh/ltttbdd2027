import SwiftUI

struct CategoryScreen: View {
    var body: some View {
        NavigationStack {
            CategoryList()
                .navigationTitle("Category")
                .navigationDestination(for: Product.self) { p in
                    ProductDetailScreen(p: p)
                }
        }
    }
}

#Preview {
    CategoryScreen()
}
