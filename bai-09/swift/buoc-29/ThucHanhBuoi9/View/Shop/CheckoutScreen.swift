import SwiftData
import SwiftUI

struct CheckoutScreen: View {
    let user: UserModel
    let items: [CartItemModel]
    @Environment(\.dismiss) private var dismiss
    @State private var payment = PaymentMethod.cash
    @State private var shipping = ShippingMethod.standard

    var body: some View {
        NavigationStack {
            Form {
                Section("Order") {
                    ForEach(items) { item in
                        LabeledContent(
                            "\(item.product?.name ?? "N/A") × \(item.quantity)",
                            value: "$\(item.subtotal)"
                        )
                    }
                }
                Section("Delivery to") {
                    Text(user.fullName).font(.headline)
                    Text(user.phone.isEmpty ? "No phone number" : user.phone)
                    Text(user.address.isEmpty ? "No address" : user.address)
                }
                Section {
                    // Kiểu inline: hiện đủ các lựa chọn, chỉ chọn được một
                    Picker("Shipping method", selection: $shipping) {
                        ForEach(ShippingMethod.allCases, id: \.self) { method in
                            Text("\(method.rawValue) (\(feeText(method.fee)))").tag(method)
                        }
                    }
                    .pickerStyle(.inline)
                }
                Section("Payment method") {
                    // Kiểu mặc định: bấm vào mới xổ danh sách
                    Picker("Payment", selection: $payment) {
                        ForEach(PaymentMethod.allCases, id: \.self) { method in
                            Text(method.rawValue).tag(method)
                        }
                    }
                }
                Section("Total") {
                    LabeledContent("Subtotal", value: "$\(subtotal)")
                    LabeledContent("Shipping fee", value: "$\(shipping.fee)")
                    LabeledContent("Amount to pay", value: "$\(subtotal + shipping.fee)")
                        .font(.headline)
                }
                Section {
                    Button("Place order", systemImage: "checkmark.circle") { }
                        .frame(maxWidth: .infinity)
                }
            }
            .navigationTitle("Checkout")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") { dismiss() }
                }
            }
        }
    }

    private var subtotal: Int {
        items.reduce(0) { $0 + $1.subtotal }
    }

    private func feeText(_ fee: Int) -> String {
        fee == 0 ? "Free" : "$\(fee)"
    }
}
