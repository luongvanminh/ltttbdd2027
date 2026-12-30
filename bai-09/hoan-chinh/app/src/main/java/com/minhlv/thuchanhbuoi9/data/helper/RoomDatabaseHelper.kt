package com.minhlv.thuchanhbuoi9.data.helper

import androidx.compose.foundation.lazy.items
import com.minhlv.thuchanhbuoi9.data.local.AppDatabase
import com.minhlv.thuchanhbuoi9.data.local.CartEntity
import com.minhlv.thuchanhbuoi9.data.local.RatingEntity
import com.minhlv.thuchanhbuoi9.data.local.UserEntity
import com.minhlv.thuchanhbuoi9.data.model.CartLine
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.CheckoutResult
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.OrderWithItems
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.model.RegisterForm
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class RoomDatabaseHelper(database: AppDatabase) : BaseDatabaseHelper {
    private val userDao = database.userDao()
    private val categoryDao = database.categoryDao()
    private val productDao = database.productDao()
    private val cartDao = database.cartDao()
    private val ratingDao = database.ratingDao()
    private val orderDao = database.orderDao()

    // Tài khoản: dùng Dispatchers.Default vì băm mật khẩu tốn CPU
    override suspend fun createAccount(form: RegisterForm, role: String): UserModel? =
        withContext(Dispatchers.Default) {
            if (userDao.findByUsername(form.username) != null) {
                null
            } else {
                val salt = PasswordHasher.newSalt()
                val user = UserEntity(
                    username = form.username,
                    passwordHash = PasswordHasher.hash(form.password, salt),
                    salt = salt,
                    fullName = form.fullName,
                    gender = form.gender,
                    birthDate = form.birthDate ?: 0,
                    email = form.email,
                    phone = form.phone,
                    address = form.address,
                    role = role
                )
                val id = userDao.insert(user)
                user.copy(id = id.toInt()).toModel()
            }
        }

    override suspend fun login(username: String, password: String): UserModel? =
        withContext(Dispatchers.Default) {
            val user = userDao.findByUsername(username)
            if (user != null &&
                PasswordHasher.verify(password, user.salt, user.passwordHash)
            ) {
                user.toModel()
            } else {
                null
            }
        }

    override suspend fun user(id: Int): UserModel? = userDao.findById(id)?.toModel()

    // Category
    override suspend fun insertCategory(category: CategoryModel) {
        categoryDao.insert(category)
    }

    override fun categories(): Flow<List<CategoryModel>> = categoryDao.getAll()

    override suspend fun category(id: Int): CategoryModel? = categoryDao.getById(id)

    override suspend fun updateCategory(category: CategoryModel) {
        categoryDao.update(category)
    }

    override suspend fun deleteCategory(id: Int) {
        categoryDao.deleteById(id)
    }

    // Product
    override suspend fun insertProduct(product: ProductModel) {
        productDao.insert(product)
    }

    override fun products(): Flow<List<ProductModel>> = productDao.getAll()
    override fun productImages(productId: Int): Flow<List<String>> =
        productDao.getImages(productId)

    override suspend fun product(id: Int): ProductModel? = productDao.getById(id)

    override suspend fun updateProduct(product: ProductModel) {
        productDao.update(product)
    }

    override suspend fun deleteProduct(id: Int) {
        productDao.deleteById(id)
    }

    // Giỏ hàng
    override fun cartLines(userId: Int): Flow<List<CartLine>> = cartDao.lines(userId)

    override suspend fun addToCart(userId: Int, productId: Int, quantity: Int): Boolean {
        if (quantity < 1) return false
        val inCart = cartDao.quantity(userId, productId) ?: 0
        // Tổng số lượng trong giỏ không được vượt tồn kho
        return setCartQuantity(userId, productId, inCart + quantity)
    }

    override suspend fun setCartQuantity(userId: Int, productId: Int, quantity: Int): Boolean {
        val stock = cartDao.stock(productId) ?: 0
        if (quantity !in 1..stock) return false
        cartDao.upsert(CartEntity(userId, productId, quantity))
        return true
    }

    override suspend fun removeFromCart(userId: Int, productId: Int) {
        cartDao.delete(userId, productId)
    }

    override suspend fun checkout(info: OrderModel): CheckoutResult? =
        try {
            cartDao.checkout(info)
        } catch (e: IllegalStateException) {
            null
        }

    // Đánh giá
    override fun ratings(productId: Int): Flow<List<RatingEntity>> =
        ratingDao.forProduct(productId)

    override suspend fun rate(userId: Int, productId: Int, stars: Int) {
        ratingDao.upsert(RatingEntity(userId, productId, stars.coerceIn(1, 5)))
    }

    // Đơn hàng
    override fun userOrders(userId: Int): Flow<List<OrderModel>> =
        orderDao.userOrders(userId)

    // Kiểm tra quyền ngay ở tầng dữ liệu: đúng chủ đơn và chưa xóa
    override suspend fun orderForUser(orderId: Int, userId: Int): OrderWithItems? {
        val order = orderDao.find(orderId) ?: return null
        if (order.userId != userId || order.deletedByUser) return null
        return OrderWithItems(order, orderDao.items(orderId))
    }

    // Admin xem được mọi đơn, kể cả đơn khách đã xóa
    override suspend fun orderForAdmin(orderId: Int, adminId: Int): OrderWithItems? {
        if (userDao.findById(adminId)?.role != UserModel.ROLE_ADMIN) return null
        val order = orderDao.find(orderId) ?: return null
        return OrderWithItems(order, orderDao.items(orderId))
    }

    override suspend fun hideOrder(orderId: Int, userId: Int): Boolean =
        orderDao.softDelete(orderId, userId) == 1
}
