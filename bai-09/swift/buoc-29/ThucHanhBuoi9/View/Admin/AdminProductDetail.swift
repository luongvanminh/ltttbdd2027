import SwiftUI

struct AdminProductDetail: View {
    let product: ProductModel
    @State private var isEditing = false

    var body: some View {
        if product.modelContext == nil {
            // Sản phẩm vừa bị xóa, ví dụ do xóa danh mục của nó
            ContentUnavailableView("Product not found", systemImage: "tray")
        } else {
            List {
                ProductInfo(product: product)
                ProductDescription(product: product)
            }
            .navigationTitle("Product Detail")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                Button("Edit", systemImage: "pencil") { isEditing = true }
            }
            .sheet(isPresented: $isEditing) {
                AdminProductForm(product: product)
            }
        }
    }
}
