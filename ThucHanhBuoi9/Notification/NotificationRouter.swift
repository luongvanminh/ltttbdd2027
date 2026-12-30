import Foundation
import Observation
import UserNotifications

// Đơn hàng cần mở. Identifiable để dùng được với .sheet(item:)
struct OpenedOrder: Identifiable {
    let id: Int    // mã đơn
}

// iPhone gọi lớp này khi có việc liên quan đến thông báo
@Observable
final class NotificationRouter: NSObject, UNUserNotificationCenterDelegate {
    static let shared = NotificationRouter()

    var openedOrder: OpenedOrder?    // nil: không có đơn nào cần mở

    // Ứng dụng đang mở: vẫn hiện thông báo ở đầu màn hình
    func userNotificationCenter(
        _ center: UNUserNotificationCenter,
        willPresent notification: UNNotification,
        withCompletionHandler completionHandler: @escaping (UNNotificationPresentationOptions) -> Void
    ) {
        completionHandler([.banner, .list, .sound])
    }

    // Người dùng bấm vào thông báo: đọc mã đơn gửi kèm
    func userNotificationCenter(
        _ center: UNUserNotificationCenter,
        didReceive response: UNNotificationResponse,
        withCompletionHandler completionHandler: @escaping () -> Void
    ) {
        let info = response.notification.request.content.userInfo
        if let number = info["orderNumber"] as? Int {
            openedOrder = OpenedOrder(id: number)
        }
        completionHandler()
    }
}
