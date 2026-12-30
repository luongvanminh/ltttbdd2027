import Foundation

// Số cột của lưới theo chiều rộng cửa sổ, tính bằng điểm
func gridColumns(for width: CGFloat) -> Int {
    if width >= 840 {
        4
    } else if width >= 600 {
        3
    } else {
        2
    }
}
