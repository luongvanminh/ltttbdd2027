import SwiftUI

struct ProductDetail: View {
    let productId: Int

    @Environment(ProductViewModel.self) private var productViewModel
    @Environment(CategoryViewModel.self) private var categoryViewModel
    @State private var isEditing = false

    // Tìm theo id nên luôn là dữ liệu mới nhất
    private var product: ProductModel? {
        productViewModel.products?.first { $0.id == productId }
    }

    private var categoryName: String {
        guard let category = categoryViewModel.categories?.first(where: { $0.id == product?.catId })
        else { return "N/A" }
        return "\(category.id ?? 0) - \(category.name)"
    }

    var body: some View {
        Group {
            if let product {
                ScrollView {
                    VStack(alignment: .leading, spacing: 12) {
                        ProductImage(img: product.img)
                            .frame(maxWidth: .infinity)
                            .frame(height: 260)
                        Text(product.name)
                            .font(.title2)
                            .bold()
                        Text("Price: $\(product.price)")
                            .font(.title3)
                            .foregroundStyle(.blue)
                        Text("Category: \(categoryName)")
                        Text(product.desc.isEmpty ? "No description" : product.desc)
                    }
                    .padding(16)
                }
            } else {
                Text("Product not found")
            }
        }
        .navigationTitle("Product Detail")
        .navigationBarTitleDisplayMode(.inline)
        .toolbar {
            Button("Edit", systemImage: "pencil") { isEditing = true }
                .disabled(product == nil)
        }
        .sheet(isPresented: $isEditing) {
            ProductAdd(product: product)
        }
    }
}

#Preview {
    NavigationStack {
        ProductDetail(productId: 1)
    }
    .environment(ProductViewModel())
    .environment(CategoryViewModel())
}
