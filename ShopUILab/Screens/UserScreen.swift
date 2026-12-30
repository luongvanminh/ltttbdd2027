import SwiftUI

struct UserScreen: View {
    var body: some View {
        NavigationStack {
            List {
                HStack(spacing: 16) {
                    Image(systemName: "person")
                    VStack(alignment: .leading) {
                        Text("Lương Văn Minh")
                        Text(verbatim: "minh@example.com")
                            .font(.subheadline)
                            .foregroundStyle(.secondary)
                    }
                }
            }
            .navigationTitle("User")
        }
    }
}

#Preview {
    UserScreen()
}
