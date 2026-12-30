import UserNotifications

enum Reminder {
    // Đặt lại lịch nhắc mỗi khi số món chưa mua thay đổi
    static func schedule(left: Int) {
        let center = UNUserNotificationCenter.current()
        center.removePendingNotificationRequests(withIdentifiers: ["reminder"])
        guard left > 0 else { return }

        let content = UNMutableNotificationContent()
        content.title = "Wishlist"
        content.body = "Bạn còn \(left) món chưa mua"
        content.sound = .default

        var time = DateComponents()
        time.hour = 9                                 // 9 giờ sáng mỗi ngày
        let trigger = UNCalendarNotificationTrigger(dateMatching: time, repeats: true)
        center.add(UNNotificationRequest(identifier: "reminder", content: content, trigger: trigger))
    }
}
