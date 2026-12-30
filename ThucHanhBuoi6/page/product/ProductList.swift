import SwiftUI

struct ProductList: View {
    @Environment(ProductViewModel.self) private var productViewModel
    @State private var products: [ProductModel] = []

    private let columns = [GridItem(.flexible()), GridItem(.flexible())]

    var body: some View {
        ScrollView {
            LazyVGrid(columns: columns, spacing: 12) {
                ForEach(products) { product in
                    ItemProductView(product: product) {
                        productViewModel.addToCart(product)
                    }
                }
            }
            .padding(16)
        }
        .task {
            // Đã có dữ liệu thì không đọc lại file
            guard products.isEmpty else { return }
            products = (try? await ReadData().loadData()) ?? []
        }
    }
}

#Preview {
    ProductList()
        .environment(ProductViewModel())
}
