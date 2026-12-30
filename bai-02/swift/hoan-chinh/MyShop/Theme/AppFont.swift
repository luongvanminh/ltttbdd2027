import SwiftUI

// relativeTo: chữ vẫn to lên khi người dùng tăng cỡ chữ của máy
enum AppFont {
    static let title = Font.custom("Inter-Bold", size: 28, relativeTo: .title)
    static let title2 = Font.custom("Inter-Bold", size: 22, relativeTo: .title2)
    static let headline = Font.custom("Inter-Bold", size: 17, relativeTo: .headline)
    static let body = Font.custom("Inter-Regular", size: 17, relativeTo: .body)
    static let subheadline = Font.custom("Inter-Regular", size: 15, relativeTo: .subheadline)
    static let caption = Font.custom("Inter-Regular", size: 12, relativeTo: .caption)
}
