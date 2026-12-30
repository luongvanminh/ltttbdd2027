import Foundation

// Hình thức thanh toán
enum PaymentMethod: String, CaseIterable {
    case cash = "Cash on delivery"
    case bank = "Bank transfer"
    case card = "Credit card"
    case wallet = "E-wallet"
}

// Phương thức vận chuyển và phí vận chuyển
enum ShippingMethod: String, CaseIterable {
    case standard = "Standard delivery"
    case express = "Express delivery"
    case pickup = "Pick up at store"

    var fee: Int {
        switch self {
        case .standard: 2
        case .express: 5
        case .pickup: 0
        }
    }
}
