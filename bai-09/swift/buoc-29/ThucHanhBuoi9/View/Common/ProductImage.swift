import SwiftUI

// Hiện hình sản phẩm, dùng chung cho mọi màn hình
struct ProductImage: View {
    let img: String
    var contentMode: ContentMode = .fit

    var body: some View {
        if img.hasPrefix("http") {
            // Link trên mạng
            AsyncImage(url: URL(string: img)) { phase in
                if let image = phase.image {
                    image
                        .resizable()
                        .aspectRatio(contentMode: contentMode)
                } else if phase.error != nil {
                    brokenImage
                } else {
                    ProgressView()
                }
            }
        } else if let image = localImage {
            Image(uiImage: image)
                .resizable()
                .aspectRatio(contentMode: contentMode)
        } else {
            brokenImage
        }
    }

    private var localImage: UIImage? {
        if img.isEmpty {
            return UIImage(named: "place_holder_product.png")    // chưa chọn hình
        }
        // Tìm trong hình người dùng đã chọn trước, sau đó tìm trong hình có sẵn
        return ImageStorage.load(img) ?? UIImage(named: img)
    }

    private var brokenImage: some View {
        Image(systemName: "photo.badge.exclamationmark")
            .font(.title)
            .foregroundStyle(.secondary)
            .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}
