import Foundation

nonisolated struct Product: Decodable, Identifiable {
    let id: Int?
    let name: String?
    let price: Int?
    let img: String?
    let des: String?
}

nonisolated struct ProductResponse: Decodable {
    let data: [Product]
}
