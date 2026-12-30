import SwiftUI

struct ModifierDemo: View {
    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        VStack(alignment: .leading, spacing: 8) {
            HStack(spacing: 16) {
                // A: đệm trước, nền sau -> vùng màu to ra (đệm nằm TRONG vùng màu)
                Text("A")
                    .padding(16)
                    .background(colors.container)
                // B: nền trước, đệm sau -> lề ngoài (đệm nằm NGOÀI vùng màu)
                Text("B")
                    .background(colors.container)
                    .padding(16)
            }
            // Chuỗi modifier: kích thước, nền, cắt tròn, viền
            Text("C")
                .frame(width: 64, height: 64)
                .background(colors.container)
                .clipShape(Circle())
                .overlay {
                    Circle().stroke(colors.primary, lineWidth: 2)
                }
        }
    }
}

#Preview {
    ModifierDemo()
        .padding()
        .appTheme()
}
