import SwiftUI

// Xem hình toàn màn hình. Hình phóng to từ nhỏ rồi nảy 4 lần
struct FullScreenGallery: View {
    let images: [String]
    @Binding var page: Int?    // dùng chung với ProductGallery nên đóng lại vẫn đúng hình
    @Environment(\.dismiss) private var dismiss
    @State private var scale = 0.3

    var body: some View {
        ZStack(alignment: .topTrailing) {
            Color.black.ignoresSafeArea()
            TabView(selection: $page) {
                ForEach(images.indices, id: \.self) { index in
                    ProductImage(img: images[index])
                        .tag(index as Int?)
                }
            }
            .tabViewStyle(.page)
            .scaleEffect(scale)
            Button("Close", systemImage: "xmark.circle.fill") { close() }
                .labelStyle(.iconOnly)
                .font(.largeTitle)
                .foregroundStyle(.white)
                .padding()
        }
        .onAppear {
            withAnimation(Animation(BounceFourTimes())) { scale = 1 }
        }
    }

    private func close() {
        withoutAnimation { dismiss() }
    }
}

// Tắt hiệu ứng trượt lên có sẵn của màn hình toàn khung
func withoutAnimation(_ action: () -> Void) {
    var transaction = Transaction()
    transaction.disablesAnimations = true
    withTransaction(transaction, action)
}
