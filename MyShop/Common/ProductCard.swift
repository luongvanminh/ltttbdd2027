import SwiftUI

struct ProductCard: View {
    let product: SampleProduct

    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        VStack(alignment: .leading, spacing: 0) {
            // Nhãn MỚI nằm chồng lên góc trên trái của ảnh
            ProductImage()
                .overlay(alignment: .topLeading) {
                    if product.isNew {
                        Text("MỚI")
                            .font(AppFont.caption.bold())
                            .foregroundStyle(colors.onTertiary)
                            .padding(.horizontal, 8)
                            .padding(.vertical, 2)
                            .background(colors.tertiary, in: Capsule())
                            .padding(8)
                    }
                }

            VStack(alignment: .leading, spacing: 4) {
                Text(product.name)
                    .font(AppFont.headline)
                    .lineLimit(1)
                HStack(spacing: 4) {
                    Text("Giá:")
                    Text(product.price.toVnd())
                        .bold()
                        .foregroundStyle(colors.primary)
                }
                Text(product.stock > 0 ? "Còn \(product.stock) sản phẩm" : "Hết hàng")
                    .font(AppFont.caption)
                    .foregroundStyle(product.stock > 0 ? Color.secondary : colors.error)
            }
            .padding(16)

            Divider()
            // Bước 12 sẽ thêm hàng nút bấm ở đây
        }
        .background(.background.secondary)
        .clipShape(RoundedRectangle(cornerRadius: AppShape.medium))
    }
}

#Preview {
    ScrollView {
        VStack(spacing: 12) {
            ForEach(sampleProducts) { product in
                ProductCard(product: product)
            }
        }
        .padding()
    }
    .appTheme()
}
