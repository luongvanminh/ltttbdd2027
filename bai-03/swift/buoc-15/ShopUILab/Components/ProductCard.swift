import SwiftUI

struct ProductImage: View {
    let p: Product
    var showBadge = true

    var body: some View {
        RoundedRectangle(cornerRadius: 8)
            .fill(p.color)
            .overlay {
                Text(String(p.name.suffix(1)))
                    .font(.title)
                    .foregroundStyle(.white)
            }
            .overlay(alignment: .topTrailing) {
                if showBadge {
                    Text(ratingText(p.rating))
                        .font(.caption2)
                        .foregroundStyle(.white)
                        .padding(.horizontal, 6)
                        .padding(.vertical, 2)
                        .background(.black.opacity(0.5), in: Capsule())
                        .padding(4)
                }
            }
    }
}

struct ProductCard: View {
    let p: Product

    var body: some View {
        HStack(spacing: 12) {
            ProductImage(p: p, showBadge: false)
                .frame(width: 72, height: 72)
            VStack(alignment: .leading, spacing: 4) {
                Text(p.name).font(.headline)
                Text(p.category).font(.caption)
                Text(priceText(p.price)).fontWeight(.semibold)
            }
            // Đẩy điểm đánh giá sang mép phải
            Spacer()
            Text(ratingText(p.rating))
        }
        .padding(12)
        .background(Color(.secondarySystemBackground), in: RoundedRectangle(cornerRadius: 12))
    }
}

#Preview {
    VStack(spacing: 8) {
        ForEach(sampleProducts.prefix(3)) { p in
            ProductCard(p: p)
        }
    }
    .padding()
}
