import SwiftUI

struct LayoutDemo: View {
    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        VStack(alignment: .leading, spacing: 8) {
            Text(".leading").font(AppFont.caption)
            HStack { DemoBox("1"); DemoBox("2"); DemoBox("3") }
                .frame(maxWidth: .infinity, alignment: .leading)

            Text(".center").font(AppFont.caption)
            HStack { DemoBox("1"); DemoBox("2"); DemoBox("3") }
                .frame(maxWidth: .infinity, alignment: .center)

            Text(".trailing").font(AppFont.caption)
            HStack { DemoBox("1"); DemoBox("2"); DemoBox("3") }
                .frame(maxWidth: .infinity, alignment: .trailing)

            Text("Spacer ở giữa các ô").font(AppFont.caption)
            HStack { DemoBox("1"); Spacer(); DemoBox("2"); Spacer(); DemoBox("3") }

            Text("Spacer ở mọi chỗ trống").font(AppFont.caption)
            HStack { Spacer(); DemoBox("1"); Spacer(); DemoBox("2"); Spacer(); DemoBox("3"); Spacer() }

            // GeometryReader cho biết chỗ trống rộng bao nhiêu, để chia theo tỉ lệ
            Text("1 : 2").font(AppFont.caption)
            GeometryReader { geo in
                HStack(spacing: 0) {
                    colors.primary.frame(width: geo.size.width / 3)
                    colors.tertiary
                }
            }
            .frame(height: 32)

            Text("geo.size.width * 0.5").font(AppFont.caption)
            GeometryReader { geo in
                colors.error.frame(width: geo.size.width * 0.5)
            }
            .frame(height: 32)
        }
    }
}

// Ô vuông nhỏ có số bên trong
private struct DemoBox: View {
    let label: String

    init(_ label: String) {
        self.label = label
    }

    @Environment(\.colorScheme) private var scheme

    var body: some View {
        Text(label)
            .frame(width: 40, height: 40)
            .background(AppColors(scheme).container)
    }
}

#Preview {
    LayoutDemo()
        .padding()
        .appTheme()
}
