import SwiftUI

struct ProductRow: View {
    let product: ProductModel
    let onDelete: () -> Void
    let onEdit: () -> Void

    var body: some View {
        HStack(spacing: 12) {
            ProductImage(img: product.img, contentMode: .fill)
                .frame(width: 44, height: 44)
                .clipShape(Circle())
            VStack(alignment: .leading, spacing: 4) {
                Text(product.name)
                    .font(.headline)
                Text("Price: $\(product.price)")
                    .font(.subheadline)
            }
            Spacer()
            Button("Delete", systemImage: "trash", action: onDelete)
                .tint(.red)
            Button("Edit", systemImage: "pencil", action: onEdit)
        }
        .labelStyle(.iconOnly)
        .buttonStyle(.borderless)
    }
}
