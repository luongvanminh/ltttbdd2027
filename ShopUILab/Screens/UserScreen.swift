import SwiftUI

struct UserScreen: View {
    @Binding var profile: Profile
    @Binding var showOrders: Bool
    @State private var editing = false

    var body: some View {
        NavigationStack {
            VStack(spacing: 0) {
                UserContent(profile: profile, onEdit: { editing = true })
                Button {
                    showOrders = true
                } label: {
                    HStack(spacing: 16) {
                        Image(systemName: "bag")
                        Text("My Orders")
                        Spacer()
                        Image(systemName: "chevron.right")
                    }
                    .padding()
                }
                .foregroundStyle(.primary)
            }
            .navigationTitle("User")
            .navigationDestination(isPresented: $editing) {
                EditProfileScreen(profile: $profile)
            }
            .navigationDestination(isPresented: $showOrders) {
                OrdersScreen()
            }
        }
    }
}

#Preview {
    @Previewable @State var profile = sampleProfile
    @Previewable @State var showOrders = false
    UserScreen(profile: $profile, showOrders: $showOrders)
}
