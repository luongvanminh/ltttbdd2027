import SwiftUI

// Hình và thông tin sản phẩm, đặt trong List của màn hình chi tiết
struct ProductInfo: View {
    let product: ProductModel

    var body: some View {
        Section {
            ProductGallery(images: product.allImages)
                .listRowInsets(EdgeInsets())           // hình ra sát hai cạnh
                .listRowBackground(Color.clear)
        }
        Section("Information") {
            Text(product.name).font(.title2.bold())
            LabeledContent("Price", value: "$\(product.price)")
            LabeledContent("Category", value: product.category?.name ?? "N/A")
            LabeledContent("In stock", value: "\(product.stock)")
        }
    }
}

struct ProductDescription: View {
    let product: ProductModel

    var body: some View {
        Section("Description") {
            Text(product.desc.isEmpty ? "No description" : product.desc)
        }
    }
}
