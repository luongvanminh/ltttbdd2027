import Observation

@Observable
class ShopModel {
    private(set) var products = sampleProducts
    private(set) var likedIds: Set<Int> = []
    // Sản phẩm vừa xóa và vị trí cũ của nó, để hoàn tác
    private(set) var lastRemoved: (index: Int, product: Product)?

    // Nhấn đúp: chỉ thích, không bỏ thích
    func like(_ id: Int) {
        likedIds.insert(id)
    }

    // Nút hình tim: đang thích thì bỏ, chưa thích thì thêm
    func toggleLike(_ id: Int) {
        if likedIds.contains(id) {
            likedIds.remove(id)
        } else {
            likedIds.insert(id)
        }
    }

    func remove(_ id: Int) {
        guard let index = products.firstIndex(where: { $0.id == id }) else { return }
        lastRemoved = (index, products.remove(at: index))
    }

    // Đặt sản phẩm vừa xóa về đúng vị trí cũ
    func undoRemove() {
        guard let removed = lastRemoved else { return }
        products.insert(removed.product, at: min(removed.index, products.count))
        lastRemoved = nil
    }

    // Hết giờ hoàn tác thì quên sản phẩm vừa xóa
    func forgetRemoved() {
        lastRemoved = nil
    }

    // Giả lập tải lại từ mạng: chờ 1,2 giây rồi lấy lại danh sách đầy đủ
    @MainActor
    func refresh() async {
        try? await Task.sleep(for: .seconds(1.2))
        lastRemoved = nil
        products = sampleProducts
    }
}
