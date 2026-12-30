import SwiftUI

struct StatsGrid: View {
    var body: some View {
        Grid(horizontalSpacing: 8, verticalSpacing: 8) {
            GridRow {
                StatTile(label: "Orders", value: "12")
                StatTile(label: "Wishlist", value: "7")
            }
            GridRow {
                StatTile(label: "Reviews", value: "4")
                StatTile(label: "Points", value: "320")
            }
        }
    }
}

struct StatTile: View {
    let label: String
    let value: String

    var body: some View {
        VStack(alignment: .leading) {
            Text(value)
                .font(.title2)
            Text(label)
                .font(.caption)
        }
        .padding(12)
        .frame(maxWidth: .infinity, alignment: .leading)
        .background(Color(.secondarySystemBackground), in: RoundedRectangle(cornerRadius: 12))
    }
}

#Preview {
    StatsGrid()
        .padding()
}
