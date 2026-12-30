import SwiftUI

struct AdminHomeScreen: View {
    let user: UserModel

    var body: some View {
        VStack(spacing: 16) {
            Image(systemName: "gearshape.2.fill")
                .font(.system(size: 72))
                .foregroundStyle(.orange)
            Text("Admin page").font(.largeTitle)
            Text("Hello, \(user.fullName)").font(.title3)
        }
    }
}
