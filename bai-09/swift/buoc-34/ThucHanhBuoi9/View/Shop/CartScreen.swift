import SwiftData
import SwiftUI

struct CartScreen: View {
    let user: UserModel
    @Query private var items: [CartItemModel]
    @Environment(\.modelContext) private var context
    @State private var isCheckingOut = false

    init(user: UserModel) {
        self.user = user
        let username = user.username
        _items = Query(
            filter: #Predicate { $0.user?.username == username },
            sort: \CartItemModel.addedAt
        )
    }

    var body: some View {
        List(items) { item in
            CartRow(item: item)
                // Vuốt sang trái mới hiện nút xóa
                .swipeActions(edge: .trailing, allowsFullSwipe: false) {
                    Button("Delete", systemImage: "trash", role: .destructive) {
                        CartStore.remove(item, in: context)
                    }
                }
        }
        .overlay {
            if items.isEmpty {
                ContentUnavailableView("Your cart is empty", systemImage: "cart")
            }
        }
        // Tổng tiền nằm cố định ở cuối màn hình
        .safeAreaInset(edge: .bottom) {
            if !items.isEmpty { summary }
        }
        .navigationTitle("Cart")
        .navigationBarTitleDisplayMode(.inline)
        .sheet(isPresented: $isCheckingOut) {
            CheckoutScreen(user: user, items: items)
        }
    }

    private var summary: some View {
        VStack(spacing: 12) {
            LabeledContent("Total", value: "$\(total)")
                .font(.title2.bold())
            Button { isCheckingOut = true } label: {
                Label("Checkout", systemImage: "creditcard")
                    .frame(maxWidth: .infinity)
            }
            .buttonStyle(.borderedProminent)
            .controlSize(.large)
            .disabled(!canCheckout)
        }
        .padding(16)
        .background(.bar)
    }

    private var total: Int {
        items.reduce(0) { $0 + $1.subtotal }
    }

    // Có món vượt tồn kho thì chưa cho thanh toán
    private var canCheckout: Bool {
        items.allSatisfy { $0.isAvailable }
    }
}
