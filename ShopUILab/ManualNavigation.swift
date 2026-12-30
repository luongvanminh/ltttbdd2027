import SwiftUI

struct ManualNavigation<Content: View>: View {
    @Binding var current: Dest
    @ViewBuilder let content: (Dest) -> Content

    var body: some View {
        GeometryReader { geo in
            if geo.size.width < 600 {
                VStack(spacing: 0) {
                    content(current)
                        .frame(maxWidth: .infinity, maxHeight: .infinity)
                    Divider()
                    HStack { buttons }
                        .padding(.top, 8)
                }
            } else {
                HStack(spacing: 0) {
                    VStack(spacing: 24) { buttons }
                        .frame(width: 88)
                    Divider()
                    content(current)
                        .frame(maxWidth: .infinity, maxHeight: .infinity)
                }
            }
        }
    }

    private var buttons: some View {
        ForEach(Dest.allCases) { d in
            Button {
                current = d
            } label: {
                VStack(spacing: 4) {
                    Image(systemName: d.icon)
                    Text(d.rawValue)
                        .font(.caption2)
                }
                .frame(maxWidth: .infinity)
            }
            .foregroundStyle(current == d ? Color.blue : Color.gray)
        }
    }
}

#Preview {
    @Previewable @State var current = Dest.home
    ManualNavigation(current: $current) { d in
        Text(d.rawValue)
    }
}
