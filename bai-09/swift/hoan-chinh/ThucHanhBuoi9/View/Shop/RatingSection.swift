import SwiftData
import SwiftUI

// Điểm trung bình và 5 nút sao để người dùng đánh giá
struct RatingSection: View {
    let product: ProductModel
    let user: UserModel
    @Environment(\.modelContext) private var context

    var body: some View {
        Section("Rating") {
            LabeledContent("Average", value: summary)
            HStack {
                Spacer()
                ForEach(1...5, id: \.self) { star in
                    let isFilled = star <= (mine?.stars ?? 0)
                    Button("\(star) stars", systemImage: isFilled ? "star.fill" : "star") {
                        rate(star)
                    }
                    .foregroundStyle(isFilled ? .orange : .gray)
                    .scaleEffect(isFilled ? 1.2 : 1)    // sao được chọn phóng to nhẹ
                }
                Spacer()
            }
            .labelStyle(.iconOnly)
            .buttonStyle(.borderless)    // mỗi sao nhận bấm riêng
            .font(.title2)
            .animation(.bouncy, value: mine?.stars)
        }
    }

    // Đánh giá của người đang đăng nhập, nil nếu chưa chấm
    private var mine: RatingModel? {
        product.ratings.first { $0.user == user }
    }

    private var summary: String {
        let stars = product.ratings.map(\.stars)
        if stars.isEmpty { return "No ratings yet" }
        let average = Double(stars.reduce(0, +)) / Double(stars.count)
        return String(format: "%.1f / 5 (%d)", average, stars.count)
    }

    private func rate(_ star: Int) {
        if let mine {
            mine.stars = star    // đã chấm rồi thì sửa điểm cũ
        } else {
            context.insert(RatingModel(stars: star, user: user, product: product))
        }
        try? context.save()
    }
}
