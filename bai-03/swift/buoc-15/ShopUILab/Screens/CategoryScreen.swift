import SwiftUI

struct CategoryScreen: View {
    var body: some View {
        NavigationStack {
            CategoryList()
                .navigationTitle("Category")
        }
    }
}

#Preview {
    CategoryScreen()
}
