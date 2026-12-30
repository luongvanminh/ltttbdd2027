import SwiftUI

// Một dòng sản phẩm, dùng chung cho hai khu
struct ProductRow: View {
    let product: ProductModel

    var body: some View {
        HStack(spacing: 12) {
            ProductImage(img: product.img, contentMode: .fill)
                .frame(width: 56, height: 56)
                .clipShape(RoundedRectangle(cornerRadius: 8))
            VStack(alignment: .leading, spacing: 4) {
                Text(product.name).font(.headline)
                Text("$\(product.price) · Stock: \(product.stock)")
                    .font(.subheadline)
                    .foregroundStyle(.secondary)
            }
        }
    }
}
