import SwiftData
import SwiftUI

// Nút giỏ hàng ở góc trên bên phải, có số món
struct CartButton: View {
    let user: UserModel
    @Query private var items: [CartItemModel]

    init(user: UserModel) {
        self.user = user
        let username = user.username
        // Chỉ đọc giỏ hàng của người này
        _items = Query(filter: #Predicate { $0.user?.username == username })
    }

    var body: some View {
        NavigationLink {
            CartScreen(user: user)
        } label: {
            Image(systemName: "cart")
                .overlay(alignment: .topTrailing) {
                    if count > 0 {
                        Text("\(count)")
                            .font(.caption2.bold())
                            .foregroundStyle(.white)
                            .padding(4)
                            .background(.red, in: Circle())
                            .offset(x: 10, y: -10)
                    }
                }
        }
        .accessibilityLabel("Cart")
    }

    private var count: Int {
        items.reduce(0) { $0 + $1.quantity }
    }
}
