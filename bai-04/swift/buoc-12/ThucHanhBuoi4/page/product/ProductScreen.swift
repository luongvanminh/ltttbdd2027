import SwiftUI

struct ProductScreen: View {
    @State private var products: [Product] = []

    var body: some View {
        VStack(spacing: 0) {
            ScreenTitle(text: "Product list")
            ScrollView {
                LazyVStack(spacing: 0) {
                    ForEach(products) { product in
                        ItemProductView(item: product)
                    }
                }
            }
        }
        .task {
            // Đã có dữ liệu thì không đọc lại file
            guard products.isEmpty else { return }
            do {
                products = try await ProductProvider().loadData()
            } catch {
                print("Không đọc được productlist.json:", error)
            }
        }
    }
}

#Preview {
    ProductScreen()
}
