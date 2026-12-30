import SwiftUI

// Màn hình chính: thanh dưới có 3 mục. Mục đang chọn là một state.
struct MainPage: View {
    let account: Account?
    let onRegister: () -> Void
    let onEdit: () -> Void
    let onDelete: () -> Void

    @State private var selectedIndex = 0
    private let titles = ["Home", "Category", "Account"]

    var body: some View {
        TabView(selection: $selectedIndex) {
            Tab("Home", systemImage: "house.fill", value: 0) {
                HomeScreen(account: account, onRegister: onRegister)
            }
            Tab("Category", systemImage: "square.grid.2x2.fill", value: 1) {
                CategoryScreen()
            }
            Tab("Account", systemImage: "person.crop.circle.fill", value: 2) {
                AccountScreen(
                    account: account, onRegister: onRegister, onEdit: onEdit, onDelete: onDelete
                )
            }
        }
        .navigationTitle(titles[selectedIndex])
        .navigationBarTitleDisplayMode(.inline)
    }
}

#Preview {
    NavigationStack {
        MainPage(account: nil, onRegister: {}, onEdit: {}, onDelete: {})
    }
}
