import SwiftUI

struct TypographyDemo: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            Text("title: My Shop").font(AppFont.title)
            Text("title2: My Shop").font(AppFont.title2)
            Text("headline: My Shop").font(AppFont.headline)
            Text("body: My Shop").font(AppFont.body)
            Text("subheadline: My Shop").font(AppFont.subheadline)
            Text("caption: My Shop").font(AppFont.caption)
            Text("Đoạn văn bản rất dài dùng để thử lệnh lineLimit của Text")
                .lineLimit(1)
                .foregroundStyle(.secondary)
        }
    }
}

#Preview {
    TypographyDemo()
        .padding()
        .appTheme()
}
