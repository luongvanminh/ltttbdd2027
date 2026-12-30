import SwiftUI

struct DetailBody<Gallery: View, Info: View>: View {
    @ViewBuilder let gallery: Gallery
    @ViewBuilder let info: Info

    var body: some View {
        GeometryReader { geo in
            if geo.size.width < 600 {
                ScrollView {
                    VStack(spacing: 0) {
                        gallery
                            .frame(height: 240)
                        info
                            .padding()
                    }
                }
            } else {
                HStack(alignment: .top, spacing: 16) {
                    gallery
                        .frame(maxWidth: .infinity, maxHeight: .infinity)
                    ScrollView {
                        info
                    }
                    .frame(maxWidth: .infinity)
                }
                .padding()
            }
        }
    }
}

struct DetailBodyDemo: View {
    var body: some View {
        DetailBody {
            Color.gray.opacity(0.4)
                .overlay { Text("Gallery") }
        } info: {
            Text("Info")
                .frame(maxWidth: .infinity, alignment: .leading)
        }
    }
}

#Preview("Narrow", traits: .fixedLayout(width: 400, height: 500)) {
    DetailBodyDemo()
}

#Preview("Wide", traits: .fixedLayout(width: 840, height: 500)) {
    DetailBodyDemo()
}
