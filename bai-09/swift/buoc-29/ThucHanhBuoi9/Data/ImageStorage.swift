import UIKit

enum ImageStorage {
    // Thư mục riêng của ứng dụng để giữ hình người dùng chọn
    static let folder = URL.documentsDirectory.appending(path: "product_images")

    // Trả về tên file đã lưu, nil nếu không ghi được
    static func save(_ data: Data) -> String? {
        let name = "\(UUID().uuidString).img"
        do {
            try FileManager.default.createDirectory(at: folder, withIntermediateDirectories: true)
            try data.write(to: folder.appending(path: name))
            return name
        } catch {
            return nil
        }
    }

    static func load(_ name: String) -> UIImage? {
        UIImage(contentsOfFile: folder.appending(path: name).path(percentEncoded: false))
    }
}
