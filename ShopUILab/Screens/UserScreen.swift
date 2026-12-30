import SwiftUI

struct UserScreen: View {
    @Binding var profile: Profile
    @State private var editing = false

    var body: some View {
        NavigationStack {
            List {
                HStack(spacing: 16) {
                    Image(systemName: "person")
                    VStack(alignment: .leading) {
                        Text(profile.name)
                        Text(verbatim: "\(profile.email)\n\(profile.phone)")
                            .font(.subheadline)
                            .foregroundStyle(.secondary)
                    }
                }
                Button("Edit profile") { editing = true }
            }
            .navigationTitle("User")
            .navigationDestination(isPresented: $editing) {
                EditProfileScreen(profile: $profile)
            }
        }
    }
}

#Preview {
    @Previewable @State var profile = sampleProfile
    UserScreen(profile: $profile)
}
