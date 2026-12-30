import SwiftUI

struct Product: Identifiable, Hashable {
    let id: Int
    let name: String
    let price: Double
    let category: String
    let rating: Double
    let color: Color
}

let categories = ["Shoes", "T-shirts", "Shorts", "Jackets", "Bags"]

private let brands = ["Nike", "Adidas", "Puma"]

private let palette: [Color] = [.indigo, .teal, .pink, .orange, .brown]

let sampleProducts: [Product] = (0..<40).map { i in
    Product(
        id: i,
        name: "\(brands[i % brands.count]) \(i + 1)",
        price: 9.99 + Double(i) * 7,
        category: categories[i % categories.count],
        rating: 3 + Double(i % 5) * 0.4,
        color: palette[i % palette.count]
    )
}

// Đổi số thành chữ, ví dụ 9.99 thành "$9.99"
func priceText(_ price: Double) -> String {
    "$" + String(format: "%.2f", price)
}

func ratingText(_ rating: Double) -> String {
    "★ " + String(format: "%.1f", rating)
}
