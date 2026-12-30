import SwiftUI

struct HomeScreen: View {
    var body: some View {
        Text("Home page")
            .font(.titleStyle)
            .foregroundStyle(Color.titleColor)
            .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

#Preview {
    HomeScreen()
}
