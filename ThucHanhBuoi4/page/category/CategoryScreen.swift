import SwiftUI

struct CategoryScreen: View {
    @State private var categories: [Category] = []

    var body: some View {
        VStack(spacing: 0) {
            ScreenTitle(text: "Category list")
            ScrollView {
                LazyVStack(spacing: 0) {
                    ForEach(categories) { category in
                        ItemCategoryView(category: category)
                    }
                }
            }
        }
        .task {
            // Đã có dữ liệu thì không đọc lại file
            guard categories.isEmpty else { return }
            do {
                categories = try await CategoryProvider().loadData()
            } catch {
                print("Không đọc được categorylist.json:", error)
            }
        }
    }
}

#Preview {
    CategoryScreen()
}
