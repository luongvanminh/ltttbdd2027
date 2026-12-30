import SwiftUI

struct ItemProductView: View {
    let item: Product

    var body: some View {
        HStack(alignment: .top, spacing: 16) {
            // Hình ảnh sản phẩm (kích thước cố định)
            AssetImage(name: item.img ?? "")
                .frame(width: 80, height: 100)
                .clipShape(RoundedRectangle(cornerRadius: 8))
                .accessibilityHidden(true)

            // Thông tin sản phẩm
            VStack(alignment: .leading, spacing: 8) {
                Text(item.name ?? "")
                    .font(.system(size: 16, weight: .bold))
                    .foregroundStyle(.black)
                    .lineLimit(1)
                Text(item.des ?? "")
                    .font(.system(size: 14))
                    .foregroundStyle(.gray)
                    .lineLimit(2)
                Text(verbatim: "\(item.price ?? 0) VNĐ")
                    .font(.system(size: 16, weight: .bold))
                    .foregroundStyle(Color(hex: 0x4CAF50))
            }
            .frame(maxWidth: .infinity, alignment: .leading)
        }
        .padding(12)
        .background(.white, in: RoundedRectangle(cornerRadius: 12))
        .shadow(color: .black.opacity(0.2), radius: 4, y: 2)
        .padding(.horizontal, 16)
        .padding(.vertical, 8)
    }
}

#Preview {
    ItemProductView(item: Product(
        id: 1,
        name: "Giày chạy bộ nam Nike Free đỏ",
        price: 3290000,
        img: "nike_01.jpg",
        des: "Giày chạy bộ thân dệt đỏ rực, logo trắng nổi bật, đế mềm uốn theo bàn chân."
    ))
}
