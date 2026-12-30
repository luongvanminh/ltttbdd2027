import SwiftUI

struct UserContent: View {
    let profile: Profile
    let onEdit: () -> Void
    @State private var notify = true

    private let links = ["Orders", "Wishlist", "Addresses", "Payments", "Coupons", "Help"]

    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 16) {
                ProfileHeader(name: profile.name, email: profile.email, onEdit: onEdit)
                StatsGrid()
                    .padding(.horizontal)
                ScrollView(.horizontal) {
                    HStack(spacing: 8) {
                        ForEach(links, id: \.self) { link in
                            Button(link) { }
                                .buttonStyle(.bordered)
                        }
                    }
                }
                .contentMargins(.horizontal, 16, for: .scrollContent)
                .scrollIndicators(.hidden)
                settings
                    .padding(.horizontal)
            }
        }
    }

    private var settings: some View {
        VStack(alignment: .leading, spacing: 16) {
            Text("SETTINGS")
                .font(.caption)
                .foregroundStyle(.secondary)
            Toggle(isOn: $notify) {
                Text("Notifications")
                Text("Order updates and promotions")
            }
            HStack {
                Text("Language")
                Spacer()
                Text("English")
                    .foregroundStyle(.secondary)
                Image(systemName: "chevron.right")
            }
        }
    }
}

#Preview {
    UserContent(profile: sampleProfile, onEdit: { })
}
