import SwiftUI

struct ProductGallery: View {
    let p: Product
    @State private var page = 0

    var body: some View {
        TabView(selection: $page) {
            ForEach(0..<3, id: \.self) { i in
                // Mỗi trang nhạt dần để dễ phân biệt
                ProductImage(p: p, showBadge: false)
                    .opacity(1 - Double(i) * 0.25)
                    .tag(i)
            }
        }
        .tabViewStyle(.page(indexDisplayMode: .never))
        .overlay(alignment: .bottom) {
            HStack(spacing: 6) {
                ForEach(0..<3, id: \.self) { i in
                    Circle()
                        .fill(.white.opacity(page == i ? 1 : 0.5))
                        .frame(width: 8, height: 8)
                }
            }
            .padding(8)
        }
    }
}

#Preview {
    ProductGallery(p: sampleProducts[2])
        .frame(height: 240)
}
