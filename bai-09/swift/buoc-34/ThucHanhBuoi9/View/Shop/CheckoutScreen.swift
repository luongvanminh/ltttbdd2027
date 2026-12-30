import SwiftData
import SwiftUI

struct CheckoutScreen: View {
    let user: UserModel
    let items: [CartItemModel]
    @Environment(\.modelContext) private var context
    @Environment(\.dismiss) private var dismiss
    @State private var payment = PaymentMethod.cash
    @State private var shipping = ShippingMethod.standard
    @State private var result: String?       // kết quả đặt hàng, nil: chưa đặt
    @State private var isSuccess = false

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
                    Button("Place order", systemImage: "checkmark.circle") { placeOrder() }
                        .frame(maxWidth: .infinity)
                        .disabled(items.isEmpty || result != nil)
                }
            }
            .navigationTitle("Checkout")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") { dismiss() }
                }
            }
            .alert(isSuccess ? "Order placed" : "Order failed", isPresented: isShowingResult) {
                Button("OK") { dismiss() }
            } message: {
                Text(result ?? "")
            }
        }
    }

    private var isShowingResult: Binding<Bool> {
        Binding(
            get: { result != nil },
            set: { if !$0 { result = nil } }
        )
    }

    private func placeOrder() {
        let order = OrderStore.checkout(
            user: user, payment: payment, shipping: shipping, in: context
        )
        isSuccess = order != nil
        if let order {
            result = """
            Amount: $\(order.total)
            Payment: \(order.payment)
            Shipping: \(order.shipping)
            """
        } else {
            result = "Some products are out of stock. Please check your cart."
        }
    }

    private var subtotal: Int {
        items.reduce(0) { $0 + $1.subtotal }
    }

    private func feeText(_ fee: Int) -> String {
        fee == 0 ? "Free" : "$\(fee)"
    }
}
