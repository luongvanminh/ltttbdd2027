import SwiftData
import SwiftUI

// Người dùng chỉ xem danh mục
struct CategoryList: View {
    @Query(sort: \CategoryModel.name) private var categories: [CategoryModel]

    var body: some View {
        NavigationStack {
            List(categories) { category in
                CategoryRow(category: category)
            }
            .overlay {
                if categories.isEmpty {
                    ContentUnavailableView("No category yet", systemImage: "tray")
                }
            }
            .navigationTitle("Category List")
        }
    }
}
