import SwiftUI

struct FakeLoading: View {
    @State private var running = false
    @State private var progress = 0.0

    var body: some View {
        VStack(alignment: .leading, spacing: 8) {
            Button("Tải dữ liệu") { running = true }
                .buttonStyle(.bordered)
                .disabled(running)

            if running && progress == 0 {
                ProgressView()    // chưa biết tiến độ: vòng xoay
            }
            if progress > 0 {
                ProgressView(value: progress)    // biết tiến độ: 0.0 đến 1.0
                Text("\(Int((progress * 100).rounded()))%")
            }
        }
        // Chạy lại mỗi khi running đổi giá trị
        .task(id: running) {
            if running { await load() }
        }
    }

    private func load() async {
        do {
            progress = 0
            try await Task.sleep(for: .milliseconds(1500))
            for i in 1...10 {
                try await Task.sleep(for: .milliseconds(300))
                progress = Double(i) / 10
            }
        } catch {
            // Rời màn hình giữa chừng thì dừng lại, không cần làm gì thêm
        }
        running = false
    }
}

#Preview {
    FakeLoading()
        .padding()
        .appTheme()
}
