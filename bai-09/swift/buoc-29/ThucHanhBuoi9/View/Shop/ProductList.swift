import SwiftData
import SwiftUI

struct ProductList: View {
    let user: UserModel
    @Query(sort: \ProductModel.name) private var products: [ProductModel]
    @AppStorage("shopGrid") private var isGrid = false    // nhớ kiểu xem đã chọn
    @Environment(\.modelContext) private var context
    @State private var message: String?

    var body: some View {
        NavigationStack {
            Group {
                if isGrid {
                    gridView
                } else {
                    listView
                }
            }
            .overlay {
                if products.isEmpty {
                    ContentUnavailableView("No product yet", systemImage: "tray")
                }
            }
            .safeAreaInset(edge: .top) { ListGridPicker(isGrid: $isGrid) }
            .navigationTitle("Product List")
            .navigationBarTitleDisplayMode(.inline)
            .navigationDestination(for: ProductModel.self) { product in
                ProductDetail(product: product, user: user)
            }
            .toolbar { CartButton(user: user) }
        }
        .overlay(alignment: .bottom) { MessageBanner(message: $message) }
    }

    private func addButton(_ product: ProductModel) -> some View {
        Button("Add to cart", systemImage: "cart.badge.plus") {
            message = CartStore.add(product, for: user, in: context)
        }
        .labelStyle(.iconOnly)
        .buttonStyle(.borderless)
        .disabled(product.stock == 0)    // hết hàng thì nút bị mờ
    }

    private var listView: some View {
        List(products) { product in
            NavigationLink(value: product) {
                HStack {
                    ProductRow(product: product)
                    Spacer()
                    addButton(product)
                }
            }
        }
    }

    private var gridView: some View {
        ScrollView {
            LazyVGrid(columns: [GridItem(spacing: 12), GridItem()], spacing: 12) {
                ForEach(products) { product in
                    ProductGridItem(product: product) { addButton(product) }
                }
            }
            .padding(12)
        }
        .background(Color(uiColor: .systemGroupedBackground))
    }
}
