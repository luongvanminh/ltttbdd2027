import Foundation

struct Product: Identifiable, Hashable {
    let id: Int
    let name: String
    let price: Int
    let desc: String
    let image: String
}

// 3290000 thành 3,290,000 đ
func formatPrice(_ price: Int) -> String {
    price.formatted(.number.locale(Locale(identifier: "en_US"))) + " đ"
}
