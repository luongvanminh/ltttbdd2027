import SwiftUI

struct CategoryChips: View {
    let categories: [String]

    var body: some View {
        ScrollView(.horizontal, showsIndicators: false) {
            HStack(spacing: 8) {
                ForEach(categories, id: \.self) { name in
                    Button(name) {}
                        .buttonStyle(.bordered)
                }
            }
        }
    }
}

#Preview {
    CategoryChips(categories: sampleCategories)
        .padding()
        .appTheme()
}
