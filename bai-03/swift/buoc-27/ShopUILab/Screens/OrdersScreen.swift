import SwiftUI

struct OrdersScreen: View {
    var body: some View {
        List(0..<6, id: \.self) { i in
            VStack(alignment: .leading) {
                Text(verbatim: "Order #\(1000 + i)")
                Text("Delivered \(i + 1) days ago")
                    .font(.subheadline)
                    .foregroundStyle(.secondary)
            }
        }
        .listStyle(.plain)
        .navigationTitle("My Orders")
        .navigationBarTitleDisplayMode(.inline)
        .toolbar(.hidden, for: .tabBar)
        .safeAreaInset(edge: .bottom, spacing: 0) {
            TrackingPanel()
        }
    }
}

struct TrackingPanel: View {
    @State private var isOpen = false

    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Capsule()
                .fill(.secondary)
                .frame(width: 36, height: 5)
                .frame(maxWidth: .infinity)
            Text("Tracking")
                .font(.headline)
            ForEach(["Packed", "Shipped", "Out for delivery"], id: \.self) { stage in
                Label(stage, systemImage: "checkmark.circle.fill")
            }
        }
        .padding()
        // Lúc đóng chỉ thấy 110 điểm phía trên, phần còn lại bị cắt
        .frame(height: isOpen ? 260 : 110, alignment: .top)
        .clipped()
        .background(.bar)
        .contentShape(Rectangle())
        .onTapGesture { toggle(!isOpen) }
        .gesture(
            DragGesture().onEnded { value in
                toggle(value.translation.height < 0)
            }
        )
    }

    private func toggle(_ open: Bool) {
        withAnimation { isOpen = open }
    }
}

#Preview {
    NavigationStack {
        OrdersScreen()
    }
}
