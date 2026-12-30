import SwiftUI

// Chi tiết đơn hàng. Đơn đã mua chỉ để xem, không sửa được
struct OrderDetail: View {
    let order: OrderModel
    var canDelete = false                        // chỉ người mua mới có nút xóa
    @State private var deleting: OrderModel?
    @Environment(\.dismiss) private var dismiss

    var body: some View {
        List {
            Section("Order #\(order.number)") {
                LabeledContent("Date", value: order.createdAt.timeText)
                if order.deletedByUser {
                    LabeledContent("Status", value: "Deleted by customer")
                }
            }
            Section("Products") {
                ForEach(order.sortedItems) { item in
                    LabeledContent(
                        "\(item.productName) × \(item.quantity)",
                        value: "$\(item.subtotal)"
                    )
                }
            }
            Section("Delivery to") {
                Text(order.receiverName).font(.headline)
                Text(order.phone.isEmpty ? "No phone number" : order.phone)
                Text(order.address.isEmpty ? "No address" : order.address)
            }
            Section("Payment") {
                LabeledContent("Payment method", value: order.payment)
                LabeledContent("Shipping method", value: order.shipping)
                LabeledContent("Subtotal", value: "$\(order.subtotal)")
                LabeledContent("Shipping fee", value: "$\(order.shippingFee)")
                LabeledContent("Total", value: "$\(order.total)")
                    .font(.headline)
            }
            if canDelete {
                Section {
                    Button("Delete order", role: .destructive) { deleting = order }
                }
            }
        }
        // Xóa xong thì quay về danh sách
        .modifier(DeleteOrderAlert(deleting: $deleting, onDeleted: { dismiss() }))
        .navigationTitle("Order Detail")
        .navigationBarTitleDisplayMode(.inline)
    }
}
