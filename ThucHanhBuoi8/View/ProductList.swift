import SwiftData
import SwiftUI

struct ProductList: View {
    @Query(sort: \ProductModel.name) private var products: [ProductModel]
    @Environment(\.modelContext) private var context
    @AppStorage("isGrid") private var isGrid = false    // nhớ kiểu xem đã chọn
    @State private var isAdding = false
    @State private var editing: ProductModel?
    @State private var deleting: ProductModel?    // sản phẩm đang chờ hỏi lại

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
                    ContentUnavailableView {
                        Label("No product yet", systemImage: "tray")
                    } actions: {
                        Button("Load sample data") {
                            SampleData.loadProducts(into: context)
                        }
                    }
                }
            }
            .navigationTitle("Product List")
            .navigationDestination(for: ProductModel.self) { product in
                ProductDetail(product: product)
            }
            .toolbar {
                Button(
                    isGrid ? "Switch to List View" : "Switch to Grid View",
                    systemImage: isGrid ? "list.bullet" : "square.grid.2x2"
                ) { isGrid.toggle() }
                Button("Add New Product", systemImage: "plus") { isAdding = true }
            }
            .sheet(isPresented: $isAdding) {
                ProductAdd(product: nil)
            }
            .sheet(item: $editing) { product in
                ProductAdd(product: product)
            }
            .alert("Delete product", isPresented: isAsking, presenting: deleting) { product in
                Button("Delete", role: .destructive) { context.delete(product) }
                Button("Cancel", role: .cancel) { }
            } message: { product in
                Text("Delete \"\(product.name)\"?")
            }
        }
    }

    // Hộp thoại hiện khi deleting có giá trị, đóng lại thì xóa giá trị đó
    private var isAsking: Binding<Bool> {
        Binding(
            get: { deleting != nil },
            set: { if !$0 { deleting = nil } }
        )
    }

    private var listView: some View {
        List(products) { product in
            NavigationLink(value: product) {
                ProductRow(
                    product: product,
                    onDelete: { deleting = product },
                    onEdit: { editing = product }
                )
            }
        }
    }

    private var gridView: some View {
        ScrollView {
            LazyVGrid(columns: [GridItem(spacing: 12), GridItem()], spacing: 12) {
                ForEach(products) { product in
                    ProductGridItem(
                        product: product,
                        onDelete: { deleting = product },
                        onEdit: { editing = product }
                    )
                }
            }
            .padding(12)
        }
        .background(Color(uiColor: .systemGroupedBackground))
    }
}
