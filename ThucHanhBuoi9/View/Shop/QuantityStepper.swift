import SwiftUI

// Ô nhập số lượng có hai nút giảm và tăng
struct QuantityStepper: View {
    @Binding var text: String    // để dạng chữ vì người dùng có thể xóa trống ô
    let max: Int

    var body: some View {
        HStack(spacing: 16) {
            Button("Decrease", systemImage: "minus.circle.fill") { text = String(number - 1) }
                .disabled(number <= 1)
            TextField("Quantity", text: $text)
                .keyboardType(.numberPad)
                .multilineTextAlignment(.center)
                .frame(width: 64)
            Button("Increase", systemImage: "plus.circle.fill") { text = String(number + 1) }
                .disabled(number >= max)
        }
        .font(.title2)
        .labelStyle(.iconOnly)
        .buttonStyle(.borderless)
        .frame(maxWidth: .infinity)
    }

    // Ô trống hoặc không phải số thì coi là 0
    private var number: Int { Int(text) ?? 0 }
}
