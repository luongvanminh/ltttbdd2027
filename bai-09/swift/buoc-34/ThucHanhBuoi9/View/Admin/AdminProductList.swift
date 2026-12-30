import SwiftData
import SwiftUI

struct AdminProductList: View {
    @Query(sort: \ProductModel.name) private var products: [ProductModel]
    @Environment(\.modelContext) private var context
    @AppStorage("adminGrid") private var isGrid = false    // nhớ kiểu xem đã chọn
    @State private var isAdding = false
    @State private var editing: ProductModel?     // sản phẩm đang sửa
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
            // Đặt hai nút chọn cố định phía trên danh sách
            .safeAreaInset(edge: .top) { ListGridPicker(isGrid: $isGrid) }
            .navigationTitle("Manage Products")
            .navigationBarTitleDisplayMode(.inline)
            .navigationDestination(for: ProductModel.self) { product in
                AdminProductDetail(product: product)
            }
            .toolbar {
                Button("Add New Product", systemImage: "plus") { isAdding = true }
            }
            .sheet(isPresented: $isAdding) {
                AdminProductForm(product: nil)
            }
            .sheet(item: $editing) { product in
                AdminProductForm(product: product)
            }
            .alert("Delete product", isPresented: isAsking, presenting: deleting) { product in
                Button("Delete", role: .destructive) {
                    context.delete(product)
                    try? context.save()
                }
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
                ProductRow(product: product)
            }
            .swipeActions(edge: .trailing, allowsFullSwipe: false) {
                // Không ghi role: .destructive, vì dòng chỉ mất sau khi đồng ý xóa
                Button("Delete", systemImage: "trash") { deleting = product }
                    .tint(.red)
                Button("Edit", systemImage: "pencil") { editing = product }
                    .tint(.blue)
            }
        }
    }

    private var gridView: some View {
        ScrollView {
            LazyVGrid(columns: [GridItem(spacing: 12), GridItem()], spacing: 12) {
                ForEach(products) { product in
                    ProductGridItem(product: product) {
                        Button("Edit", systemImage: "pencil") { editing = product }
                        Button("Delete", systemImage: "trash") { deleting = product }
                            .tint(.red)
                    }
                }
            }
            .padding(12)
        }
        .background(Color(uiColor: .systemGroupedBackground))
    }
}
