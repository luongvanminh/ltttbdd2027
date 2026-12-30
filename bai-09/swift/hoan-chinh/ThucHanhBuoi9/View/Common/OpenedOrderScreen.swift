import SwiftData
import SwiftUI

// Đơn hàng mở từ thông báo. Kiểm tra quyền xem trước khi hiện
struct OpenedOrderScreen: View {
    let user: UserModel
    @Query private var found: [OrderModel]
    @Environment(\.dismiss) private var dismiss

    init(number: Int, user: UserModel) {
        self.user = user
        _found = Query(filter: #Predicate { $0.number == number })
    }

    var body: some View {
        NavigationStack {
            Group {
                if let order = found.first, canView(order) {
                    OrderDetail(order: order, canDelete: !user.isAdmin)
                } else {
                    ContentUnavailableView(
                        "Order not found or you do not have permission to view it",
                        systemImage: "lock"
                    )
                }
            }
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") { dismiss() }
                }
            }
        }
    }

    // Admin xem được mọi đơn, người mua chỉ xem đơn của mình và chưa xóa
    private func canView(_ order: OrderModel) -> Bool {
        user.isAdmin || (order.user == user && !order.deletedByUser)
    }
}
