import UserNotifications

enum Notifications {
    // iOS chỉ hỏi người dùng một lần duy nhất, các lần gọi sau trả lời ngay
    static func askPermission() async {
        _ = try? await UNUserNotificationCenter.current()
            .requestAuthorization(options: [.alert, .sound])
    }

    static func show(id: String, title: String, body: String) {
        let content = UNMutableNotificationContent()
        content.title = title
        content.body = body
        content.sound = .default
        let request = UNNotificationRequest(identifier: id, content: content, trigger: nil)  // nil: hiện ngay
        UNUserNotificationCenter.current().add(request)
    }
}
