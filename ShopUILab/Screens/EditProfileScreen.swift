import SwiftUI

struct EditProfileScreen: View {
    @Binding var profile: Profile
    @Environment(\.dismiss) private var dismiss

    var body: some View {
        ProfileForm(profile: profile) { newProfile in
            profile = newProfile
            dismiss()
        }
        .navigationTitle("Edit profile")
        .navigationBarTitleDisplayMode(.inline)
        .toolbar(.hidden, for: .tabBar)
    }
}

#Preview {
    @Previewable @State var profile = sampleProfile
    NavigationStack {
        EditProfileScreen(profile: $profile)
    }
}
