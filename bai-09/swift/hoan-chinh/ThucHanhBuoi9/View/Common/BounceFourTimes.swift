import SwiftUI

// Hiệu ứng tự viết: chạy đến đích rồi nảy lại 4 lần, lần sau thấp hơn lần trước
nonisolated struct BounceFourTimes: CustomAnimation {
    let duration: TimeInterval = 1.5

    // value: quãng đường phải đi. time: số giây đã chạy. Trả về nil là đã xong
    func animate<V: VectorArithmetic>(
        value: V, time: TimeInterval, context: inout AnimationContext<V>
    ) -> V? {
        guard time < duration else { return nil }
        return value.scaled(by: progress(time / duration))
    }

    // Đổi phần thời gian đã qua (0 đến 1) thành phần quãng đường đã đi (0 đến 1)
    func progress(_ fraction: Double) -> Double {
        // Đoạn đầu dài 1, bốn lần nảy dài 1.2, 0.72, 0.432 và 0.2592
        var time = fraction * 3.6112
        if time <= 1 { return time * time }
        time -= 1
        var half = 0.6    // nửa độ dài của lần nảy đang xét
        for _ in 1...3 where time > 2 * half {
            time -= 2 * half
            half *= 0.6    // lần nảy sau ngắn hơn
        }
        return 1 - max(0, half * half - (time - half) * (time - half))
    }
}
