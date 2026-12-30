import SwiftUI

struct ProfileHeader: View {
    let name: String
    let email: String
    let onEdit: () -> Void

    var body: some View {
        HStack(spacing: 16) {
            Circle()
                .fill(.blue)
                .frame(width: 64, height: 64)
            VStack(alignment: .leading, spacing: 4) {
                Text(name)
                    .font(.headline)
                Text(email)
                    .font(.caption)
            }
            .lineLimit(1)
            .frame(maxWidth: .infinity, alignment: .leading)
            Button("Edit", action: onEdit)
                .buttonStyle(.bordered)
        }
        .padding()
    }
}

#Preview {
    ProfileHeader(name: "Lương Văn Minh", email: "minh@example.com", onEdit: { })
}
