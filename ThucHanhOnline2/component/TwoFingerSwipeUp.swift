import SwiftUI
import UIKit

// SwiftUI chưa có cử chỉ kéo bằng hai ngón, nên mượn UIPanGestureRecognizer của UIKit
struct TwoFingerSwipeUp: UIGestureRecognizerRepresentable {
    let onSwipeUp: () -> Void

    func makeCoordinator(converter: CoordinateSpaceConverter) -> Coordinator {
        Coordinator()
    }

    func makeUIGestureRecognizer(context: Context) -> UIPanGestureRecognizer {
        let recognizer = UIPanGestureRecognizer()
        recognizer.minimumNumberOfTouches = 2
        recognizer.maximumNumberOfTouches = 2
        recognizer.delegate = context.coordinator
        return recognizer
    }

    func handleUIGestureRecognizerAction(_ recognizer: UIPanGestureRecognizer, context: Context) {
        // Nhấc tay lên mới xét: vuốt lên ít nhất 80 điểm thì tính
        if recognizer.state == .ended, recognizer.translation(in: recognizer.view).y < -80 {
            onSwipeUp()
        }
    }

    class Coordinator: NSObject, UIGestureRecognizerDelegate {
        // Cho phép chạy cùng lúc với cử chỉ cuộn của danh sách
        func gestureRecognizer(
            _ gestureRecognizer: UIGestureRecognizer,
            shouldRecognizeSimultaneouslyWith other: UIGestureRecognizer
        ) -> Bool {
            true
        }
    }
}
