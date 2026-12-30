import SwiftUI

struct OnboardingScreen: View {
    let onDone: () -> Void
    @State private var page = 0

    private let pages = [
        ("Browse", "Find products fast"),
        ("Compare", "List, grid or gallery"),
        ("Order", "Checkout in seconds")
    ]

    private var isLast: Bool { page == pages.count - 1 }

    var body: some View {
        VStack(spacing: 16) {
            HStack {
                Spacer()
                Button("Skip", action: onDone)
            }
            TabView(selection: $page) {
                ForEach(pages.indices, id: \.self) { i in
                    VStack(spacing: 8) {
                        Text(pages[i].0)
                            .font(.largeTitle)
                        Text(pages[i].1)
                    }
                    .tag(i)
                }
            }
            .tabViewStyle(.page(indexDisplayMode: .never))
            HStack(spacing: 8) {
                ForEach(pages.indices, id: \.self) { i in
                    Circle()
                        .fill(page == i ? Color.blue : Color.gray.opacity(0.4))
                        .frame(width: 10, height: 10)
                }
            }
            Button(isLast ? "Start" : "Next") {
                if isLast {
                    onDone()
                } else {
                    withAnimation { page += 1 }
                }
            }
            .buttonStyle(.borderedProminent)
        }
        .padding(24)
    }
}

#Preview {
    OnboardingScreen(onDone: { })
}
