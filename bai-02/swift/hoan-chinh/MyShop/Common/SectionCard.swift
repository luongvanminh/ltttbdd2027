import SwiftUI

struct SectionCard<Content: View>: View {
    let title: String
    @ViewBuilder let content: Content    // nội dung do nơi gọi đưa vào

    @Environment(\.colorScheme) private var scheme

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text(title)
                .font(AppFont.headline)
                .foregroundStyle(AppColors(scheme).primary)
            content
        }
        .frame(maxWidth: .infinity, alignment: .leading)
        .padding(16)
        .overlay {
            RoundedRectangle(cornerRadius: AppShape.medium)
                .stroke(.separator)
        }
    }
}

#Preview {
    SectionCard(title: "Danh mục") { CategoryChips(categories: sampleCategories) }
        .padding()
        .appTheme()
}
