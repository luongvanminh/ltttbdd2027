import SwiftUI

// Ba mức dừng của tấm trượt
enum SheetLevel: CaseIterable {
    case peek, half, full

    // Khoảng cách từ cạnh trên của vùng nội dung tới tấm trượt
    func top(in height: CGFloat) -> CGFloat {
        switch self {
        case .peek: height - 96
        case .half: height * 0.5
        case .full: height * 0.15
        }
    }
}

struct DetailSheet: View {
    let product: Product
    @State private var level = SheetLevel.peek
    // Quãng đang kéo, tự về 0 khi thả tay
    @GestureState private var dragY: CGFloat = 0

    var body: some View {
        GeometryReader { box in
            let height = box.size.height
            let top = currentTop(in: height)

            // Lớp mờ đậm dần theo vị trí của tấm trượt, chạm vào thì thu lại
            Color.black
                .opacity(0.5 * progress(top: top, height: height))
                .allowsHitTesting(level != .peek)
                .onTapGesture { move(to: .peek) }
                .accessibilityHidden(true)

            VStack(alignment: .leading, spacing: 8) {
                // Thanh nắm
                Capsule()
                    .fill(.gray)
                    .frame(width: 40, height: 4)
                    .frame(maxWidth: .infinity)
                HStack {
                    Text(formatPrice(product.price)).font(.title2)
                    Spacer()
                    // Cách thay thế cho thao tác kéo
                    Button(level == .peek ? "Chi tiết" : "Thu gọn") {
                        move(to: level == .peek ? .half : .peek)
                    }
                }
                Text(product.name).font(.headline)
                Text(product.desc)
                Text("Đổi trả trong 7 ngày. Giao hàng toàn quốc.")
                Spacer()
            }
            .padding(.horizontal, 24)
            .padding(.vertical, 12)
            .frame(height: height * 0.85)
            .background(.background, in: RoundedRectangle(cornerRadius: 24))
            .shadow(radius: 8)
            .offset(y: top)
            .gesture(drag(in: height))
        }
    }

    // Vị trí đang đứng: mức hiện tại cộng quãng đang kéo, không vượt hai đầu
    private func currentTop(in height: CGFloat) -> CGFloat {
        let highest = SheetLevel.full.top(in: height)
        let lowest = SheetLevel.peek.top(in: height)
        return min(max(level.top(in: height) + dragY, highest), lowest)
    }

    private func drag(in height: CGFloat) -> some Gesture {
        // Đo theo màn hình, vì chính tấm trượt cũng đang di chuyển
        DragGesture(coordinateSpace: .global)
            .updating($dragY) { value, state, _ in
                state = value.translation.height
            }
            .onEnded { value in
                // Tính cả đà tay: hất nhanh thì đi xa hơn quãng đã kéo
                let target = level.top(in: height) + value.predictedEndTranslation.height
                let nearest = SheetLevel.allCases.min {
                    abs($0.top(in: height) - target) < abs($1.top(in: height) - target)
                }
                move(to: nearest ?? .peek)
            }
    }

    private func move(to newLevel: SheetLevel) {
        withAnimation(.spring) { level = newLevel }
    }

    // 0 khi ở mức thấp nhất, 1 khi mở hết
    private func progress(top: CGFloat, height: CGFloat) -> Double {
        let highest = SheetLevel.full.top(in: height)
        let lowest = SheetLevel.peek.top(in: height)
        return lowest > highest ? (lowest - top) / (lowest - highest) : 0
    }
}

#Preview {
    DetailSheet(product: sampleProducts[0])
}
