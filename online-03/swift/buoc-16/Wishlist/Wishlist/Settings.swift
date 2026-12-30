import Foundation

enum Settings {
    static let pushKey = "push"
    static let trackingKey = "tracking"

    static var trackingAllowed: Bool {                // chưa lưu gì thì là false: mặc định TẮT
        get { UserDefaults.standard.bool(forKey: trackingKey) }
        set { UserDefaults.standard.set(newValue, forKey: trackingKey) }
    }

    static var installId: String {                    // số ngẫu nhiên, tạo một lần
        if let saved = UserDefaults.standard.string(forKey: "installId") { return saved }
        let new = UUID().uuidString
        UserDefaults.standard.set(new, forKey: "installId")
        return new
    }
}
