import SwiftUI

// Ghi một dòng ra khung Console của Xcode
func log(_ message: String) {
    print(message)
}

// In dòng ngăn cách giữa các bài
func tieuDe(_ ten: String) {
    log("===== \(ten) =====")
}

// Biểu mẫu: mỗi nhãn là một ô nhập; bấm nút thì trả về các chuỗi đã nhập
struct InputForm: View {
    let labels: [String]
    let onSubmit: ([String]) -> Void
    @State private var values: [String]    // nơi giữ chữ đang nhập

    init(labels: [String], onSubmit: @escaping ([String]) -> Void) {
        self.labels = labels
        self.onSubmit = onSubmit
        // tạo sẵn số ô nhập bằng số nhãn
        _values = State(initialValue: Array(repeating: "", count: labels.count))
    }

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            ForEach(labels.indices, id: \.self) { i in
                TextField(labels[i], text: $values[i])
                    .textFieldStyle(.roundedBorder)
            }
            Button("Chạy") {
                onSubmit(values)
            }
            .buttonStyle(.borderedProminent)
            Spacer()
        }
        .padding(16)
    }
}
