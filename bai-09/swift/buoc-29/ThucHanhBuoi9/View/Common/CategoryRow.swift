import SwiftUI

// Một dòng danh mục, dùng chung cho hai khu
struct CategoryRow: View {
    let category: CategoryModel

    var body: some View {
        HStack(spacing: 16) {
            // Chữ cái đầu của tên, nằm trong hình tròn
            Text(String(category.name.prefix(1)))
                .font(.headline)
                .frame(width: 40, height: 40)
                .background(Color(uiColor: .systemGroupedBackground), in: Circle())
            VStack(alignment: .leading, spacing: 4) {
                Text(category.name).font(.headline)
                Text(category.desc)
                    .font(.subheadline)
                    .foregroundStyle(.secondary)
            }
        }
    }
}
