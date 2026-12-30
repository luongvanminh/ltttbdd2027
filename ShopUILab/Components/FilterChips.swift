import SwiftUI

struct CategoryChips: View {
    @Binding var selected: Set<String>

    var body: some View {
        FlowLayout(spacing: 8) {
            ForEach(categories, id: \.self) { c in
                let isOn = selected.contains(c)
                Button(isOn ? "✓ \(c)" : c) {
                    if isOn {
                        selected.remove(c)
                    } else {
                        selected.insert(c)
                    }
                }
                .buttonStyle(.bordered)
                .buttonBorderShape(.capsule)
                .tint(isOn ? Color.blue : Color.gray)
            }
        }
    }
}

#Preview {
    @Previewable @State var selected: Set<String> = ["Shoes"]
    CategoryChips(selected: $selected)
        .frame(width: 220)
}
