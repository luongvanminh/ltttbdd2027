import Foundation

// Dữ liệu nhận về từ máy chủ
struct Product: Codable, Identifiable {
    let id: String
    var name = ""
    var price = 0.0
    var description = ""
    var image = ""
}

// Trường nào thiếu hoặc bằng null thì dùng giá trị mặc định
extension Product {
    init(from decoder: any Decoder) throws {
        let c = try decoder.container(keyedBy: CodingKeys.self)
        id = try c.decode(String.self, forKey: .id)
        name = try c.decodeIfPresent(String.self, forKey: .name) ?? ""
        price = try c.decodeIfPresent(Double.self, forKey: .price) ?? 0
        description = try c.decodeIfPresent(String.self, forKey: .description) ?? ""
        image = try c.decodeIfPresent(String.self, forKey: .image) ?? ""
    }
}

// Dữ liệu gửi đi khi thêm hoặc sửa, không có id
struct ProductBody: Encodable {
    let name: String
    let price: Double
    let description: String
    let image: String
}
