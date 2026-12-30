import SwiftUI

struct Staircase: Layout {
    var step: CGFloat = 24

    func sizeThatFits(proposal: ProposedViewSize, subviews: Subviews, cache: inout ()) -> CGSize {
        let sizes = subviews.map { $0.sizeThatFits(.unspecified) }
        let maxWidth = sizes.map(\.width).max() ?? 0
        let steps = CGFloat(max(subviews.count - 1, 0))
        return CGSize(
            width: maxWidth + step * steps,
            height: sizes.map(\.height).reduce(0, +)
        )
    }

    func placeSubviews(in bounds: CGRect, proposal: ProposedViewSize, subviews: Subviews, cache: inout ()) {
        var x = bounds.minX
        var y = bounds.minY
        for subview in subviews {
            subview.place(at: CGPoint(x: x, y: y), proposal: .unspecified)
            x += step
            y += subview.sizeThatFits(.unspecified).height
        }
    }
}

struct PromoSteps: View {
    var body: some View {
        Staircase {
            ForEach(1...3, id: \.self) { i in
                Text("Promo \(i)")
                    .frame(width: 160, height: 56)
                    .background(.indigo.opacity(0.2))
            }
        }
    }
}

#Preview {
    PromoSteps()
}
