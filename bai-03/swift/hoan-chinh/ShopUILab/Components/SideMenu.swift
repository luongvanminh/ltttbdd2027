import SwiftUI

struct SideMenu<Content: View>: View {
    @Binding var isOpen: Bool
    @ViewBuilder let content: Content

    var body: some View {
        ZStack(alignment: .leading) {
            if isOpen {
                // Lớp mờ phía sau, bấm vào thì đóng ngăn kéo
                Color.black.opacity(0.4)
                    .ignoresSafeArea()
                    .onTapGesture { isOpen = false }
                    .transition(.opacity)
                VStack(alignment: .leading, spacing: 24) {
                    content
                }
                .padding(24)
                .frame(width: 280, alignment: .leading)
                .frame(maxHeight: .infinity, alignment: .top)
                .background(Color(.systemBackground))
                .transition(.move(edge: .leading))
            }
        }
        .animation(.easeInOut(duration: 0.25), value: isOpen)
    }
}

#Preview {
    @Previewable @State var isOpen = true
    SideMenu(isOpen: $isOpen) {
        Text("ShopUI Lab")
            .font(.title2)
        Button("My Orders") { isOpen = false }
    }
}
