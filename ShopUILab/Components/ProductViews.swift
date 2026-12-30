import SwiftUI

struct ProductListView: View {
    let products: [Product]

    var body: some View {
        ScrollView {
            LazyVStack(spacing: 8) {
                ForEach(products) { p in
                    ProductCard(p: p)
                }
            }
            .padding()
        }
    }
}

#Preview {
    ProductListView(products: sampleProducts)
}
