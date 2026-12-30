import SwiftUI

struct LikeCard: View {
    let product: Product
    let liked: Bool
    let onOpen: () -> Void
    let onLike: () -> Void
    let onToggleLike: () -> Void
    let onRemove: () -> Void
    // Mỗi lần nhấn đúp thì tăng 1, tim lớn hiện ra rồi biến mất
    @State private var burst = 0

    var body: some View {
        VStack(alignment: .leading, spacing: 0) {
            photo
            HStack {
                VStack(alignment: .leading, spacing: 4) {
                    Text(product.name).font(.headline)
                    Text(formatPrice(product.price)).foregroundStyle(.red)
                }
                Spacer()
                Button(liked ? "Bỏ thích" : "Thích", systemImage: liked ? "heart.fill" : "heart", action: onToggleLike)
                    .foregroundStyle(liked ? .red : .gray)
                    // Hình tim đổi có hiệu ứng khi liked đổi
                    .contentTransition(.symbolEffect(.replace))
                    .animation(.easeInOut(duration: 0.3), value: liked)
                // Nút ba chấm mở cùng menu, dành cho người không nhấn giữ được
                Menu("Mở menu", systemImage: "ellipsis") { menuItems }
            }
            .labelStyle(.iconOnly)
            .buttonStyle(.borderless)
            .font(.title3)
            .padding()
        }
        .background(Color(white: 0.95), in: RoundedRectangle(cornerRadius: 12))
        .clipShape(RoundedRectangle(cornerRadius: 12))
        // Cả thẻ nhận được cú chạm, kể cả chỗ trống
        .contentShape(Rectangle())
        // Nhấn đúp phải viết trước nhấn một lần
        .onTapGesture(count: 2) {
            burst += 1
            onLike()
        }
        .onTapGesture { onOpen() }
        .contextMenu { menuItems }
        .sensoryFeedback(.impact, trigger: burst)
    }

    private var photo: some View {
        // Khung trống giữ đúng tỉ lệ, hình phủ kín khung
        Color.clear
            .aspectRatio(1.6, contentMode: .fit)
            .overlay { AssetImage(name: product.image).scaledToFill() }
            .clipped()
            .overlay {
                Image(systemName: "heart.fill")
                    .font(.system(size: 80))
                    .foregroundStyle(.white)
                    // Đi qua từng mức: ẩn, phóng to, về cỡ vừa, rồi ẩn lại
                    .phaseAnimator([0.0, 1.2, 1.0], trigger: burst) { heart, scale in
                        heart.scaleEffect(scale)
                    } animation: { _ in
                        .spring(duration: 0.3, bounce: 0.4)
                    }
            }
    }

    // Dùng chung cho nhấn giữ và nút ba chấm
    @ViewBuilder
    private var menuItems: some View {
        Button("Xem ảnh", systemImage: "photo", action: onOpen)
        Button(liked ? "Bỏ thích" : "Thích", systemImage: "heart", action: onToggleLike)
        Button("Xóa khỏi danh sách", systemImage: "trash", role: .destructive, action: onRemove)
    }
}

#Preview {
    LikeCard(
        product: sampleProducts[0], liked: true,
        onOpen: {}, onLike: {}, onToggleLike: {}, onRemove: {}
    )
        .padding()
}
