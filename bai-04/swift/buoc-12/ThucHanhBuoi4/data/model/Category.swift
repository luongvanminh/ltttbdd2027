import Foundation

nonisolated struct Category: Decodable, Identifiable {
    let id: Int?
    let name: String?
    let img: String?
}

// Đối tượng gốc của file JSON: { "data": [ ... ] }
nonisolated struct CategoryResponse: Decodable {
    let data: [Category]
}
