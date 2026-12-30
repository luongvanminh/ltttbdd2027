import SwiftUI

struct ProductScreen: View {
    var body: some View {
        NavigationStack {
            ProductListView(products: sampleProducts)
                .navigationTitle("Products")
                .navigationBarTitleDisplayMode(.inline)
        }
    }
}

#Preview {
    ProductScreen()
}
