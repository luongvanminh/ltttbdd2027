import Foundation

// Lưu hình người dùng chọn vào thư mục riêng của ứng dụng
nonisolated enum ImageStorage {
    static let folder = "product_images"

    // Trả về đường dẫn ngắn, ví dụ product_images/ABC.img. nil nếu không lưu được
    static func save(_ data: Data) -> String? {
        let path = "\(folder)/\(UUID().uuidString).img"
        do {
            try FileManager.default.createDirectory(at: url(folder), withIntermediateDirectories: true)
            try data.write(to: url(path))
            return path
        } catch {
            return nil
        }
    }

    // Đường dẫn đầy đủ, phải tính lại mỗi lần vì iPhone có thể đổi chỗ của ứng dụng
    static func url(_ path: String) -> URL {
        URL.documentsDirectory.appending(path: path)
    }
}
