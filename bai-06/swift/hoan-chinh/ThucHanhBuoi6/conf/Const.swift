import SwiftUI

extension Color {
    static let titleColor = Color(red: 11 / 255, green: 7 / 255, blue: 233 / 255)
    static let cartTitleColor = Color(red: 255 / 255, green: 193 / 255, blue: 7 / 255)
    static let borderColor = Color(red: 3 / 255, green: 169 / 255, blue: 244 / 255)
    static let selectedColor = Color(red: 34 / 255, green: 150 / 255, blue: 243 / 255)
}

extension Font {
    static let titleStyle = Font.system(size: 32)
}

// 30190000 -> 30,190,000
func formatPrice(_ price: Int) -> String {
    price.formatted(.number.locale(Locale(identifier: "en_US")))
}
