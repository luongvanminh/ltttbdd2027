import SwiftUI

struct HomeScreen: View {
    let user: UserModel

    var body: some View {
        VStack(spacing: 16) {
            Image(systemName: "bag.fill")
                .font(.system(size: 72))
                .foregroundStyle(.tint)
            Text("Home page").font(.largeTitle)
            Text("Hello, \(user.fullName)").font(.title3)
        }
    }
}
