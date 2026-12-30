import Foundation

struct WishlistStore {
    private var file: URL {
        URL.documentsDirectory.appending(path: "wishlist.json")
    }

    func load() -> [Item] {
        do {
            if FileManager.default.fileExists(atPath: file.path(percentEncoded: false)) {
                return try read(file)                 // dữ liệu của người dùng
            }
            guard let seed = Bundle.main.url(forResource: "seed", withExtension: "json") else {
                return []
            }
            return try read(seed)                     // dữ liệu mẫu
        } catch {
            return []                                 // file hỏng: bắt đầu lại
        }
    }

    func save(_ items: [Item]) {
        let encoder = JSONEncoder()
        encoder.outputFormatting = .prettyPrinted
        do {
            // .atomic: ghi file tạm trước rồi đổi tên, không mất dữ liệu nếu app bị tắt giữa chừng
            try encoder.encode(items).write(to: file, options: .atomic)
        } catch {
            print("Không lưu được:", error)
        }
    }

    private func read(_ url: URL) throws -> [Item] {
        try JSONDecoder().decode([Item].self, from: Data(contentsOf: url))
    }
}
