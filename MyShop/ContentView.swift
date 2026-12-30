import SwiftUI

struct ContentView: View {
    @State private var darkMode = false

    var body: some View {
        Lab2Screen(darkMode: $darkMode)
            .appTheme()
            .preferredColorScheme(darkMode ? .dark : nil)    // nil: theo cài đặt của máy
    }
}

#Preview {
    ContentView()
}
