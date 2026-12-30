import SwiftUI

// Hiện hình sản phẩm, dùng chung cho các màn hình
struct ProductImage: View {
    let img: String
    var contentMode: ContentMode = .fit

    var body: some View {
        if img.hasPrefix("http") {
            AsyncImage(url: URL(string: img)) { phase in
                if let image = phase.image {
                    image.resizable().aspectRatio(contentMode: contentMode)
                } else if phase.error != nil {
                    brokenImage
                } else {
                    ProgressView()          // đang tải hình
                }
            }
        } else if let image = localImage {
            Image(uiImage: image).resizable().aspectRatio(contentMode: contentMode)
        } else {
            brokenImage
        }
    }

    // Hình nằm sẵn trong máy
    private var localImage: UIImage? {
        if img.isEmpty {
            return UIImage(named: "place_holder_product.png")
        }
        if img.hasPrefix(ImageStorage.folder) {
            return UIImage(contentsOfFile: ImageStorage.url(img).path(percentEncoded: false))
        }
        // Chỉ lấy tên file ở cuối, ví dụ nike_01.jpg
        return UIImage(named: URL(filePath: img).lastPathComponent)
    }

    private var brokenImage: some View {
        Image(systemName: "exclamationmark.triangle")
            .font(.title)
            .foregroundStyle(.gray)
    }
}

#Preview {
    ProductImage(img: "nike_01.jpg")
        .frame(height: 200)
}
