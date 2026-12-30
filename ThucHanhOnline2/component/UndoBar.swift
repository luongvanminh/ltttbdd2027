import SwiftUI

struct UndoBar: View {
    let name: String
    let onUndo: () -> Void

    var body: some View {
        HStack {
            Text("Đã xóa \(name)")
            Spacer()
            Button("Hoàn tác", action: onUndo)
                .bold()
        }
        .padding()
        .background(.regularMaterial, in: RoundedRectangle(cornerRadius: 12))
        .padding()
    }
}

#Preview {
    UndoBar(name: "Giày chạy bộ đỏ", onUndo: {})
}
