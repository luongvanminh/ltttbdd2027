import SwiftUI

// Một màn hình là một struct theo View, phần giao diện viết trong body
struct HomeScreen: View {
    let name: String

    var body: some View {
        VStack(alignment: .leading) {
            Text("Home page")
            Text("Xin chào, \(name)!")
        }
    }
}

#Preview("Sáng") {
    HomeScreen(name: "Minh")
        .appTheme()
}

#Preview("Tối") {
    HomeScreen(name: "Minh")
        .appTheme()
        .preferredColorScheme(.dark)
}
