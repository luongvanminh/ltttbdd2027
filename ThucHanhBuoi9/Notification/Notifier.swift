import Foundation
import UserNotifications

// Nơi duy nhất tạo và hẹn giờ thông báo của ứng dụng
enum Notifier {
    // Hỏi quyền. iPhone chỉ hỏi một lần, những lần sau tự bỏ qua
    static func askPermission() async {
        _ = try? await UNUserNotificationCenter.current()
            .requestAuthorization(options: [.alert, .sound])
    }

    // 1. Đăng ký thành công
    static func registered(_ user: UserModel) {
        show(
            id: "account-\(user.username)",
            title: "Registration successful",
            body: "Welcome \(user.fullName)! Your account \"\(user.username)\" is ready."
        )
    }

    // 2. Chi tiết đơn hàng, hiện sau khi thanh toán 1 phút
    static func orderPlaced(_ order: OrderModel) {
        var lines = ["Total: $\(order.total) (shipping $\(order.shippingFee))"]
        for item in order.sortedItems {
            lines.append("\(item.productName) × \(item.quantity): $\(item.subtotal)")
        }
        lines.append("Payment: \(order.payment)")
        lines.append("Shipping: \(order.shipping)")
        show(
            id: "order-\(order.number)",
            title: "Order #\(order.number) placed successfully",
            body: lines.joined(separator: "\n"),
            after: 60,
            orderNumber: order.number
        )
    }

    // 3. Người dùng xóa đơn hàng
    static func orderDeleted(_ order: OrderModel) {
        // Hủy thông báo đang hẹn và gỡ thông báo đang hiện của đơn này
        let center = UNUserNotificationCenter.current()
        center.removePendingNotificationRequests(withIdentifiers: ["order-\(order.number)"])
        center.removeDeliveredNotifications(withIdentifiers: ["order-\(order.number)"])
        show(
            id: "deleted-\(order.number)",
            title: "Order deleted",
            body: "Order #\(order.number) has been deleted from your history."
        )
    }

    // 4. Sản phẩm vừa được mua hết
    static func soldOut(_ product: ProductModel) {
        show(
            id: "stock-\(product.name)",
            title: "Out of stock",
            body: "\"\(product.name)\" is sold out."
        )
    }

    // seconds: số giây phải chờ trước khi hiện
    // orderNumber: mã đơn sẽ mở khi bấm vào thông báo
    private static func show(
        id: String, title: String, body: String, after seconds: Double = 1, orderNumber: Int? = nil
    ) {
        let content = UNMutableNotificationContent()
        content.title = title
        content.body = body
        content.sound = .default
        if let orderNumber {
            content.userInfo = ["orderNumber": orderNumber]    // gửi kèm mã đơn
        }
        let trigger = UNTimeIntervalNotificationTrigger(timeInterval: seconds, repeats: false)
        let request = UNNotificationRequest(identifier: id, content: content, trigger: trigger)
        UNUserNotificationCenter.current().add(request)
    }
}
