import SwiftData
import SwiftUI

// Hộp thoại hỏi trước khi xóa đơn, dùng ở danh sách và màn hình chi tiết
struct DeleteOrderAlert: ViewModifier {
    @Binding var deleting: OrderModel?    // đơn đang chờ hỏi lại
    var onDeleted: () -> Void = { }
    @Environment(\.modelContext) private var context

    func body(content: Content) -> some View {
        content.alert("Delete order", isPresented: isAsking, presenting: deleting) { order in
            Button("Delete", role: .destructive) {
                OrderStore.hide(order, in: context)
                onDeleted()
            }
            Button("Cancel", role: .cancel) { }
        } message: { order in
            Text("Delete order #\(order.number) from your history?")
        }
    }

    private var isAsking: Binding<Bool> {
        Binding(
            get: { deleting != nil },
            set: { if !$0 { deleting = nil } }
        )
    }
}
