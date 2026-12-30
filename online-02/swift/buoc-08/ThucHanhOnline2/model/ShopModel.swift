import Observation

@Observable
class ShopModel {
    private(set) var products = sampleProducts
    private(set) var likedIds: Set<Int> = []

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
}
