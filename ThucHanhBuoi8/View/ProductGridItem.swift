import SwiftUI

struct ProductGridItem: View {
    let product: ProductModel
    let onDelete: () -> Void
    let onEdit: () -> Void

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            // Bấm vào hình thì mở màn hình chi tiết
            NavigationLink(value: product) {
                // Khung vuông, hình tự cắt cho vừa khung
                Color.clear
                    .aspectRatio(1, contentMode: .fit)
                    .overlay { ProductImage(img: product.img, contentMode: .fill) }
                    .clipped()
                    .contentShape(Rectangle())
            }
            .accessibilityLabel(product.name)
            Text(product.name)
                .font(.headline)
                .lineLimit(1)
                .padding(.horizontal, 8)
            Text("Price: $\(product.price)")
                .font(.subheadline)
                .padding(.horizontal, 8)
            HStack(spacing: 16) {
                Spacer()
                Button("Delete", systemImage: "trash", action: onDelete)
                    .tint(.red)
                Button("Edit", systemImage: "pencil", action: onEdit)
            }
            .labelStyle(.iconOnly)
            .buttonStyle(.borderless)
            .padding(8)
        }
        .background(.white, in: RoundedRectangle(cornerRadius: 16))
        .clipShape(RoundedRectangle(cornerRadius: 16))
    }
}
