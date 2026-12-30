import SwiftUI

// Các hình của sản phẩm: kéo ngang để xem, bấm vào một hình để phóng to
struct ProductGallery: View {
    let images: [String]
    @State private var page: Int? = 0    // hình đang ở giữa
    @State private var isFullScreen = false

    var body: some View {
        VStack(spacing: 12) {
            ScrollView(.horizontal) {
                LazyHStack(spacing: 12) {
                    ForEach(images.indices, id: \.self) { index in
                        Button {
                            page = index
                            withoutAnimation { isFullScreen = true }
                        } label: {
                            photo(images[index])
                        }
                        .buttonStyle(.plain)
                        .accessibilityLabel("Full screen")
                    }
                }
                .scrollTargetLayout()
            }
            .contentMargins(.horizontal, 40, for: .scrollContent)    // lộ một phần hình kế bên
            .scrollTargetBehavior(.viewAligned)                      // thả tay thì dừng đúng một hình
            .scrollPosition(id: $page)
            .scrollIndicators(.hidden)
            .frame(height: 280)
            if images.count > 1 {
                dots
            }
        }
        .padding(.vertical, 16)
        .fullScreenCover(isPresented: $isFullScreen) {
            FullScreenGallery(images: images, page: $page)
        }
    }

    private func photo(_ img: String) -> some View {
        Color.clear
            .overlay { ProductImage(img: img, contentMode: .fill) }
            .containerRelativeFrame(.horizontal)    // rộng bằng vùng cuộn, trừ hai lề
            .frame(height: 280)
            .clipShape(RoundedRectangle(cornerRadius: 20))
    }

    // Các chấm tròn cho biết đang ở hình thứ mấy
    private var dots: some View {
        HStack(spacing: 8) {
            ForEach(images.indices, id: \.self) { index in
                Circle()
                    .fill(index == page ? Color.accentColor : Color.gray.opacity(0.4))
                    .frame(width: 8, height: 8)
            }
        }
    }
}
