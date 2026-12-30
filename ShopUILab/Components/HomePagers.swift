import SwiftUI

struct FeaturedCarousel: View {
    var body: some View {
        ScrollView(.horizontal) {
            LazyHStack(spacing: 8) {
                ForEach(sampleProducts.prefix(8)) { p in
                    NavigationLink(value: p) {
                        ProductImage(p: p)
                            .frame(width: 180, height: 200)
                            .clipShape(RoundedRectangle(cornerRadius: 28))
                    }
                    // Hình ở hai mép nhỏ lại và mờ đi khi vuốt
                    .scrollTransition { content, phase in
                        content
                            .scaleEffect(phase.isIdentity ? 1 : 0.85)
                            .opacity(phase.isIdentity ? 1 : 0.6)
                    }
                }
            }
            .scrollTargetLayout()
        }
        .contentMargins(.horizontal, 16, for: .scrollContent)
        .scrollTargetBehavior(.viewAligned)
        .scrollIndicators(.hidden)
        .frame(height: 200)
    }
}

struct TipsPager: View {
    private let tips = [
        "Free shipping over $50",
        "New arrivals every Monday",
        "Rate products to earn points"
    ]

    var body: some View {
        ScrollView {
            VStack(spacing: 0) {
                ForEach(tips, id: \.self) { tip in
                    Text(tip)
                        .padding(.horizontal)
                        .frame(maxWidth: .infinity, alignment: .leading)
                        .frame(height: 64)
                }
            }
        }
        .scrollTargetBehavior(.paging)
        .scrollIndicators(.hidden)
        .frame(height: 64)
        .background(.orange.opacity(0.2), in: RoundedRectangle(cornerRadius: 12))
        .padding(.horizontal)
    }
}

#Preview {
    NavigationStack {
        VStack(spacing: 16) {
            FeaturedCarousel()
            TipsPager()
        }
    }
}
