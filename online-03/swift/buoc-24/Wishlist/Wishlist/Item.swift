struct Item: Codable, Identifiable {
    let id: Int
    var name: String
    var price: Double
    var note = ""
    var bought = false
}

extension Item {
    // Swift không tự dùng giá trị mặc định khi JSON thiếu khóa,
    // nên ta tự đọc note và bought bằng decodeIfPresent
    init(from decoder: any Decoder) throws {
        let box = try decoder.container(keyedBy: CodingKeys.self)
        id = try box.decode(Int.self, forKey: .id)
        name = try box.decode(String.self, forKey: .name)
        price = try box.decode(Double.self, forKey: .price)
        note = try box.decodeIfPresent(String.self, forKey: .note) ?? ""
        bought = try box.decodeIfPresent(Bool.self, forKey: .bought) ?? false
    }
}
