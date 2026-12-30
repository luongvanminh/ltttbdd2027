import SwiftUI

struct ZoomImage: View {
    let image: String
    let label: String
    private let maxScale = 4.0

    @State private var scale = 1.0
    @State private var rotation = Angle.zero
    @State private var offset = CGSize.zero
    // Mức phóng và góc xoay lúc bắt đầu cử chỉ, vì hai cử chỉ này tính từ đầu lần chạm
    @State private var startScale = 1.0
    @State private var startRotation = Angle.zero
    // Quãng kéo đã cộng vào offset ở lần báo trước
    @State private var lastDrag = CGSize.zero

    var body: some View {
        GeometryReader { box in
            AssetImage(name: image)
                .scaledToFit()
                .frame(width: box.size.width, height: box.size.height)
                .rotationEffect(rotation)
                .scaleEffect(scale)
                .offset(offset)
                .contentShape(Rectangle())
                // Đang phóng hoặc xoay thì về ban đầu, ngược lại thì phóng gấp đôi
                .onTapGesture(count: 2) {
                    if scale > 1 || rotation != .zero {
                        reset()
                    } else {
                        change(scale: 2, rotation: .zero, in: box.size)
                    }
                }
                .gesture(
                    // Ba cử chỉ chạy cùng lúc
                    magnify(in: box.size)
                        .simultaneously(with: rotate)
                        .simultaneously(with: drag(in: box.size))
                )
                .accessibilityLabel(label)
                // Bốn nút làm được mọi việc của cử chỉ hai ngón
                .overlay(alignment: .topTrailing) {
                    HStack {
                        Button("Thu nhỏ", systemImage: "minus.magnifyingglass") {
                            change(scale: max(scale / 1.5, 1), rotation: rotation, in: box.size)
                        }
                        Button("Phóng to", systemImage: "plus.magnifyingglass") {
                            change(scale: min(scale * 1.5, maxScale), rotation: rotation, in: box.size)
                        }
                        Button("Xoay phải", systemImage: "rotate.right") {
                            change(scale: scale, rotation: rotation + .degrees(90), in: box.size)
                        }
                        Button("Về ban đầu", systemImage: "arrow.counterclockwise") { reset() }
                    }
                    .labelStyle(.iconOnly)
                    .buttonStyle(.bordered)
                    .padding()
                }
        }
        .clipped()
    }

    private func magnify(in size: CGSize) -> some Gesture {
        MagnifyGesture()
            .onChanged { value in
                scale = min(max(startScale * value.magnification, 1), maxScale)
                offset = limit(offset, in: size)
            }
            .onEnded { _ in startScale = scale }
    }

    private var rotate: some Gesture {
        RotateGesture()
            .onChanged { value in rotation = startRotation + value.rotation }
            .onEnded { _ in startRotation = rotation }
    }

    private func drag(in size: CGSize) -> some Gesture {
        DragGesture()
            .onChanged { value in
                let moved = CGSize(
                    width: offset.width + value.translation.width - lastDrag.width,
                    height: offset.height + value.translation.height - lastDrag.height
                )
                offset = limit(moved, in: size)
                lastDrag = value.translation
            }
            .onEnded { _ in lastDrag = .zero }
    }

    // Hình phóng to bao nhiêu thì được kéo lệch bấy nhiêu, không cho trôi mất
    private func limit(_ value: CGSize, in size: CGSize) -> CGSize {
        let maxX = size.width * (scale - 1) / 2
        let maxY = size.height * (scale - 1) / 2
        return CGSize(
            width: min(max(value.width, -maxX), maxX),
            height: min(max(value.height, -maxY), maxY)
        )
    }

    private func change(scale newScale: Double, rotation newRotation: Angle, in size: CGSize) {
        withAnimation(.spring) {
            scale = newScale
            rotation = newRotation
            offset = limit(offset, in: size)
        }
        // Nhớ lại để lần chạm sau nối tiếp từ đây
        startScale = newScale
        startRotation = newRotation
    }

    private func reset() {
        change(scale: 1, rotation: .zero, in: .zero)
    }
}

#Preview {
    ZoomImage(image: "nike_01.jpg", label: "Giày chạy bộ đỏ")
}
