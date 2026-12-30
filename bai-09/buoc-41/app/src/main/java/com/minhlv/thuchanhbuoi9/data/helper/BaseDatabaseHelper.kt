package com.minhlv.thuchanhbuoi9.data.helper

import com.minhlv.thuchanhbuoi9.data.local.RatingEntity
import com.minhlv.thuchanhbuoi9.data.model.CartLine
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.CheckoutResult
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.OrderWithItems
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.model.RegisterForm
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import kotlinx.coroutines.flow.Flow

interface BaseDatabaseHelper {
    // Tài khoản
    // Tạo tài khoản với quyền cho trước; trả về null nếu tên đăng nhập đã có
    suspend fun createAccount(form: RegisterForm, role: String): UserModel?
    suspend fun login(username: String, password: String): UserModel?    // null: sai thông tin
    suspend fun user(id: Int): UserModel?

    // Danh mục
    suspend fun insertCategory(category: CategoryModel)
    fun categories(): Flow<List<CategoryModel>>
    suspend fun category(id: Int): CategoryModel?
    suspend fun updateCategory(category: CategoryModel)
    suspend fun deleteCategory(id: Int)

    // Sản phẩm
    suspend fun insertProduct(product: ProductModel)
    fun products(): Flow<List<ProductModel>>
    fun productImages(productId: Int): Flow<List<String>>
    suspend fun product(id: Int): ProductModel?
    suspend fun updateProduct(product: ProductModel)
    suspend fun deleteProduct(id: Int)

    // Giỏ hàng
    fun cartLines(userId: Int): Flow<List<CartLine>>
    suspend fun addToCart(userId: Int, productId: Int, quantity: Int): Boolean     // false: vượt tồn kho
    suspend fun setCartQuantity(userId: Int, productId: Int, quantity: Int): Boolean
    suspend fun removeFromCart(userId: Int, productId: Int)
    suspend fun checkout(info: OrderModel): CheckoutResult?       // null: không đủ hàng
    // Đánh giá
    fun ratings(productId: Int): Flow<List<RatingEntity>>
    suspend fun rate(userId: Int, productId: Int, stars: Int)

    // Đơn hàng
    fun userOrders(userId: Int): Flow<List<OrderModel>>
    // null: không phải đơn của người này, hoặc họ đã xóa
    suspend fun orderForUser(orderId: Int, userId: Int): OrderWithItems?
    // null: tài khoản adminId không có quyền admin
    suspend fun orderForAdmin(orderId: Int, adminId: Int): OrderWithItems?
    suspend fun hideOrder(orderId: Int, userId: Int): Boolean      // xóa mềm
}
