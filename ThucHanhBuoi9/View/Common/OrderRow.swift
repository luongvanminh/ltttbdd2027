import SwiftUI

struct OrderRow: View {
    let order: OrderModel

    var body: some View {
        HStack(spacing: 12) {
            Image(systemName: "shippingbox")
                .font(.title)
                .foregroundStyle(.tint)
            VStack(alignment: .leading, spacing: 4) {
                Text("Order #\(order.number)").font(.headline)
                Text(order.createdAt.timeText)
                    .font(.subheadline)
                    .foregroundStyle(.secondary)
            }
            Spacer()
            Text("$\(order.total)").font(.headline)
        }
    }
}
