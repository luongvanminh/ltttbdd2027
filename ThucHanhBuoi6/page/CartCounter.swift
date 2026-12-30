import SwiftUI

struct CartCounter: View {
    let count: String

    var body: some View {
        Text(count)
            .font(.system(size: 10))
            .foregroundStyle(.white)
            .frame(width: 18, height: 18)
            .background(.red, in: Circle())
    }
}

#Preview {
    CartCounter(count: "3")
}
