import Foundation

// Thêm cách viết ngày giờ cho kiểu Date có sẵn
extension Date {
    var dayText: String { text("dd/MM/yyyy") }
    var timeText: String { text("dd/MM/yyyy HH:mm") }

    private func text(_ format: String) -> String {
        let formatter = DateFormatter()
        formatter.locale = Locale(identifier: "en_US_POSIX")    // không phụ thuộc cài đặt máy
        formatter.dateFormat = format
        return formatter.string(from: self)
    }
}
