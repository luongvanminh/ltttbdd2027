import SwiftUI

// Cho biết biểu mẫu mở ra để thêm mới (product là nil) hay để sửa
struct ProductForm: Identifiable {
    let id = UUID()
    let product: ProductModel?
}

struct ProductList: View {
    @Environment(ProductViewModel.self) private var productViewModel
    @SceneStorage("isGrid") private var isGrid = false
    @State private var form: ProductForm?       // nil: biểu mẫu đang đóng
    @State private var deleteProduct: ProductModel?     // sản phẩm đang chờ xác nhận xóa
    @State private var isConfirming = false
    @State private var path: [Int] = []         // id các sản phẩm đang mở trang chi tiết

    var body: some View {
        NavigationStack(path: $path) {
            content
                .navigationTitle("Product List")
                .toolbar {
                    Button(
                        isGrid ? "Switch to List View" : "Switch to Grid View",
                        systemImage: isGrid ? "list.bullet" : "square.grid.2x2"
                    ) { isGrid.toggle() }
                    Button("Add New Product", systemImage: "plus") { form = ProductForm(product: nil) }
                }
                .navigationDestination(for: Int.self) { id in
                    ProductDetail(productId: id)
                }
        }
        .sheet(item: $form) { form in
            ProductAdd(product: form.product)
        }
        .alert("Delete product", isPresented: $isConfirming, presenting: deleteProduct) { product in
            Button("Delete", role: .destructive) {
                if let id = product.id { productViewModel.delete(id: id) }
            }
            Button("Cancel", role: .cancel) {}
        } message: { product in
            Text("Delete \"\(product.name)\"?")
        }
    }

    // Nhớ sản phẩm cần xóa rồi mới mở hộp thoại
    private func confirmDelete(_ product: ProductModel) {
        deleteProduct = product
        isConfirming = true
    }

    private func openDetail(_ product: ProductModel) {
        if let id = product.id { path.append(id) }
    }

    @ViewBuilder
    private var content: some View {
        if let products = productViewModel.products {
            if isGrid {
                ScrollView {
                    LazyVGrid(columns: [GridItem(spacing: 12), GridItem()], spacing: 12) {
                        ForEach(products) { product in
                            ProductCard(
                                product: product,
                                onDetail: { openDetail(product) },
                                onEdit: { form = ProductForm(product: product) },
                                onDelete: { confirmDelete(product) }
                            )
                        }
                    }
                    .padding(12)
                }
            } else {
                List(products) { product in
                    ProductItem(
                        product: product,
                        onDetail: { openDetail(product) },
                        onEdit: { form = ProductForm(product: product) },
                        onDelete: { confirmDelete(product) }
                    )
                }
            }
        } else {
            ProgressView()      // đang tải
        }
    }
}

// Một dòng khi xem dạng danh sách
struct ProductItem: View {
    let product: ProductModel
    let onDetail: () -> Void
    let onEdit: () -> Void
    let onDelete: () -> Void

    var body: some View {
        HStack(spacing: 12) {
            // Bấm vào hình hoặc tên thì mở trang chi tiết
            Button(action: onDetail) {
                HStack(spacing: 12) {
                    ProductImage(img: product.img, contentMode: .fill)
                        .frame(width: 44, height: 44)
                        .clipShape(Circle())
                    VStack(alignment: .leading, spacing: 4) {
                        Text(product.name)
                        Text("Price: $\(product.price)")
                            .font(.subheadline)
                            .foregroundStyle(.secondary)
                    }
                    Spacer()
                }
                .contentShape(Rectangle())      // bấm vào khoảng trống cũng được
            }
            .buttonStyle(.plain)
            Button("Delete", systemImage: "trash", action: onDelete)
                .tint(.red)
            Button("Edit", systemImage: "pencil", action: onEdit)
                .tint(.orange)
        }
        .labelStyle(.iconOnly)
        .buttonStyle(.borderless)
    }
}

// Một ô khi xem dạng lưới
struct ProductCard: View {
    let product: ProductModel
    let onDetail: () -> Void
    let onEdit: () -> Void
    let onDelete: () -> Void

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            Button(action: onDetail) {
                VStack(alignment: .leading, spacing: 4) {
                    Color.clear
                        .frame(height: 130)
                        .overlay { ProductImage(img: product.img, contentMode: .fill) }
                        .clipped()
                    Text(product.name)
                        .bold()
                        .lineLimit(1)
                        .padding(.horizontal, 8)
                    Text("Price: $\(product.price)")
                        .padding(.horizontal, 8)
                }
                .contentShape(Rectangle())
            }
            .buttonStyle(.plain)
            HStack(spacing: 16) {
                Spacer()
                Button("Delete", systemImage: "trash", action: onDelete)
                    .tint(.red)
                Button("Edit", systemImage: "pencil", action: onEdit)
                    .tint(.orange)
            }
            .padding(8)
        }
        .labelStyle(.iconOnly)
        .buttonStyle(.borderless)
        .background(Color(white: 0.95))
        .clipShape(RoundedRectangle(cornerRadius: 12))
    }
}

#Preview {
    ProductList()
        .environment(ProductViewModel())
        .environment(CategoryViewModel())
}
