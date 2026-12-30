import Foundation
import SwiftData

// Một danh mục trong file category.json
struct CategoryJSON: Decodable {
    let name: String
    let desc: String
}

enum SampleData {
    static func loadCategories(into context: ModelContext) {
        let items: [CategoryJSON] = read("category")
        for item in items {
            context.insert(CategoryModel(name: item.name, desc: item.desc))
        }
        try? context.save()
    }

    // Đọc một file JSON nằm trong ứng dụng, đổi thành danh sách
    private static func read<T: Decodable>(_ file: String) -> [T] {
        guard let url = Bundle.main.url(forResource: file, withExtension: "json"),
              let data = try? Data(contentsOf: url),
              let items = try? JSONDecoder().decode([T].self, from: data)
        else {
            print("Cannot read \(file).json")
            return []
        }
        return items
    }
}
