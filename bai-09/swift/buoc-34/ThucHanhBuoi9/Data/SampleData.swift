import Foundation
import SwiftData

// Một danh mục trong file category.json
struct CategoryJSON: Decodable {
    let name: String
    let desc: String
}

// Một sản phẩm trong file product.json
struct ProductJSON: Decodable {
    let name: String
    let price: Int
    let img: String
    let images: [String]    // các hình chụp thêm
    let desc: String
    let stock: Int
    let category: String    // tên danh mục
}

enum SampleData {
    static func loadCategories(into context: ModelContext) {
        let items: [CategoryJSON] = read("category")
        for item in items {
            context.insert(CategoryModel(name: item.name, desc: item.desc))
        }
        try? context.save()
    }

    static func loadProducts(into context: ModelContext) {
        var categories = (try? context.fetch(FetchDescriptor<CategoryModel>())) ?? []
        if categories.isEmpty {
            loadCategories(into: context)
            categories = (try? context.fetch(FetchDescriptor<CategoryModel>())) ?? []
        }
        let items: [ProductJSON] = read("product")
        for item in items {
            // Tìm danh mục cùng tên, không có thì bỏ qua sản phẩm này
            guard let category = categories.first(where: { $0.name == item.category }) else {
                continue
            }
            let product = ProductModel(
                name: item.name, price: item.price, img: item.img,
                desc: item.desc, stock: item.stock, category: category
            )
            context.insert(product)
            for (index, img) in item.images.enumerated() {
                context.insert(ProductImageModel(img: img, position: index + 1, product: product))
            }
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
