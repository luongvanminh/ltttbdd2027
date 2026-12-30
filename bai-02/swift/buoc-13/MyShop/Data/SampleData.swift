import Foundation

struct SampleProduct: Identifiable, Equatable {
    let id: Int
    let name: String
    let price: Int
    let stock: Int
    var isNew = false
}

let sampleProducts = [
    SampleProduct(id: 1, name: "Áo khoác Nike nam", price: 1_250_000, stock: 12, isNew: true),
    SampleProduct(id: 2, name: "Áo thun Adidas nữ", price: 350_000, stock: 0),
    SampleProduct(id: 3, name: "Giày chạy bộ Puma nữ", price: 1_890_000, stock: 5)
]

let sampleCategories = ["Áo thun", "Áo khoác", "Giày thể thao", "Đồ tập", "Phụ kiện"]
