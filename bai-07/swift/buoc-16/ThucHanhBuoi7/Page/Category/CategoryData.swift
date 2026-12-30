import SwiftUI

// Danh sách các danh mục
struct CategoryBuilder: View {
    @Environment(CategoryViewModel.self) private var categoryViewModel

    var body: some View {
        if let categories = categoryViewModel.categories {
            List(categories) { category in
                CategoryItem(category: category)
            }
        } else {
            ProgressView()      // đang tải
        }
    }
}

// Một danh mục trong danh sách
struct CategoryItem: View {
    let category: CategoryModel

    var body: some View {
        HStack(spacing: 16) {
            Text("\(category.id ?? 0)")
                .bold()
                .frame(width: 40, height: 40)
                .background(Color(white: 0.88), in: Circle())
            VStack(alignment: .leading, spacing: 4) {
                Text(category.name).font(.headline)
                Text(category.desc).font(.subheadline)
            }
        }
    }
}

#Preview {
    CategoryBuilder()
        .environment(CategoryViewModel())
}
