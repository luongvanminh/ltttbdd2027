import SwiftUI

// Một dòng: tên và lời giải thích bên trái, nút mẫu bên phải
private struct GalleryRow<Content: View>: View {
    let title: String
    let whenToUse: String
    @ViewBuilder let content: Content

    var body: some View {
        HStack(spacing: 12) {
            VStack(alignment: .leading) {
                Text(title).font(AppFont.headline)
                Text(whenToUse)
                    .font(AppFont.caption)
                    .foregroundStyle(.secondary)
            }
            Spacer()
            content
        }
    }
}

struct ButtonGallery: View {
    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        VStack(spacing: 12) {
            GalleryRow(title: ".borderedProminent", whenToUse: "Hành động chính: Lưu, Đăng nhập") {
                Button {} label: { Text("Prominent").foregroundStyle(colors.onPrimary) }
                    .buttonStyle(.borderedProminent)
            }
            GalleryRow(title: ".bordered", whenToUse: "Cạnh nút chính: Thêm vào giỏ") {
                Button("Bordered") {}.buttonStyle(.bordered)
            }
            GalleryRow(title: ".borderless", whenToUse: "Trong hộp thoại, trong thẻ") {
                Button("Borderless") {}.buttonStyle(.borderless)
            }
            GalleryRow(title: "Label", whenToUse: "Có cả biểu tượng và chữ") {
                Button {} label: { Label("Chia sẻ", systemImage: "square.and.arrow.up") }
                    .buttonStyle(.bordered)
            }
            GalleryRow(title: "Image", whenToUse: "Chỉ có biểu tượng: Chia sẻ") {
                Button {} label: { Image(systemName: "square.and.arrow.up").padding(12) }
                    .accessibilityLabel("Chia sẻ")
            }
            GalleryRow(title: "Image + background", whenToUse: "Hành động chính duy nhất của màn hình") {
                Button {} label: {
                    Image(systemName: "plus")
                        .foregroundStyle(colors.onPrimary)
                        .frame(width: 56, height: 56)
                        .background(colors.primary, in: RoundedRectangle(cornerRadius: AppShape.large))
                }
                .accessibilityLabel("Thêm")
            }
            GalleryRow(title: "role: .destructive", whenToUse: "Việc xóa, khó lấy lại") {
                Button("Xóa", role: .destructive) {}.buttonStyle(.bordered)
            }
            GalleryRow(title: ".controlSize(.small)", whenToUse: "Hành động nhanh theo ngữ cảnh") {
                Button("Chỉ đường") {}
                    .buttonStyle(.bordered)
                    .controlSize(.small)
            }
            GalleryRow(title: ".disabled(true)", whenToUse: "Chưa đủ điều kiện thao tác") {
                Button("Vô hiệu") {}
                    .buttonStyle(.borderedProminent)
                    .disabled(true)
            }
        }
    }
}

#Preview {
    ButtonGallery()
        .padding()
        .appTheme()
}
