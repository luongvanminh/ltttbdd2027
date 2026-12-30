import SwiftData
import SwiftUI

struct OrderList: View {
    @Query private var orders: [OrderModel]
    @State private var deleting: OrderModel?    // đơn đang chờ hỏi lại

    init(user: UserModel) {
        let username = user.username
        // Chỉ gồm đơn của người này và chưa bị xóa, đơn mới đứng trước
        _orders = Query(
            filter: #Predicate { $0.user?.username == username && $0.deletedByUser == false },
            sort: \OrderModel.number,
            order: .reverse
        )
    }

    var body: some View {
        List(orders) { order in
            NavigationLink {
                OrderDetail(order: order, canDelete: true)
            } label: {
                OrderRow(order: order)
            }
            // Không có nút sửa: đơn đã mua không được sửa
            .swipeActions(edge: .trailing, allowsFullSwipe: false) {
                Button("Delete", systemImage: "trash") { deleting = order }
                    .tint(.red)
            }
        }
        .modifier(DeleteOrderAlert(deleting: $deleting))
        .overlay {
            if orders.isEmpty {
                ContentUnavailableView("No orders yet", systemImage: "shippingbox")
            }
        }
        .navigationTitle("My Orders")
        .navigationBarTitleDisplayMode(.inline)
    }
}
