import Foundation

extension Int {
    // 1250000 thành "1.250.000 đ"
    func toVnd() -> String {
        formatted(.number.locale(Locale(identifier: "vi_VN"))) + " đ"
    }
}
