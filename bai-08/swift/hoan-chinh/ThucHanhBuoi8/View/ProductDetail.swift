import SwiftUI

struct ProductDetail: View {
    let product: ProductModel
    @State private var isEditing = false

    var body: some View {
        if product.isDeleted || product.modelContext == nil {
            // Sản phẩm vừa bị xóa, ví dụ do xóa danh mục của nó
            ContentUnavailableView("Product not found", systemImage: "tray")
        } else {
            ScrollView {
                VStack(alignment: .leading, spacing: 12) {
                    ProductImage(img: product.img)
                        .frame(maxWidth: .infinity)
                        .frame(height: 260)
                    Text(product.name)
                        .font(.title2.bold())
                    Text("Price: $\(product.price)")
                        .font(.title3)
                        .foregroundStyle(.tint)
                    Text("Category: \(product.category?.name ?? "N/A")")
                    Text(product.desc.isEmpty ? "No description" : product.desc)
                }
                .padding(16)
                .frame(maxWidth: .infinity, alignment: .leading)
            }
            .navigationTitle("Product Detail")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                Button("Edit", systemImage: "pencil") { isEditing = true }
            }
            .sheet(isPresented: $isEditing) {
                ProductAdd(product: product)
            }
        }
    }
}
