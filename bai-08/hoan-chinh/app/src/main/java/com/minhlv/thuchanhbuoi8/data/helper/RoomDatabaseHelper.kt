package com.minhlv.thuchanhbuoi8.data.helper

import com.minhlv.thuchanhbuoi8.data.local.AppDatabase
import com.minhlv.thuchanhbuoi8.data.local.UserEntity
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.data.model.UserModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class RoomDatabaseHelper(database: AppDatabase) : BaseDatabaseHelper {
    private val categoryDao = database.categoryDao()
    private val productDao = database.productDao()
    private val userDao = database.userDao()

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

    override suspend fun product(id: Int): ProductModel? = productDao.getById(id)

    override suspend fun updateProduct(product: ProductModel) {
        productDao.update(product)
    }

    override suspend fun deleteProduct(id: Int) {
        productDao.deleteById(id)
    }

    // User: dùng Dispatchers.Default vì băm mật khẩu tốn CPU
    override suspend fun register(username: String, password: String): UserModel? =
        withContext(Dispatchers.Default) {
            if (userDao.findByUsername(username) != null) {
                null
            } else {
                val salt = PasswordHasher.newSalt()
                val user = UserEntity(
                    username = username,
                    passwordHash = PasswordHasher.hash(password, salt),
                    salt = salt
                )
                val id = userDao.insert(user)
                UserModel(id.toInt(), username)
            }
        }

    override suspend fun login(username: String, password: String): UserModel? =
        withContext(Dispatchers.Default) {
            val user = userDao.findByUsername(username)
            if (user != null &&
                PasswordHasher.verify(password, user.salt, user.passwordHash)
            ) {
                UserModel(user.id, user.username)
            } else {
                null
            }
        }
}
