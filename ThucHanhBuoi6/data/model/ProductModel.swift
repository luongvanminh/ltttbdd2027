import Foundation

struct ProductModel: Decodable, Identifiable {
    let id: Int?
    let name: String?
    let price: Int?
    let img: String?
    let desc: String?
    let catId: Int?
}

// Đối tượng gốc của file JSON
struct ProductResponse: Decodable {
    let data: [ProductModel]
}
