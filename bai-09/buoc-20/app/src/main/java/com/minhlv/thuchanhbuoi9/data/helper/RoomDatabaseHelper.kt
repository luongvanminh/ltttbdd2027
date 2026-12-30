package com.minhlv.thuchanhbuoi9.data.helper

import com.minhlv.thuchanhbuoi9.data.local.AppDatabase
import com.minhlv.thuchanhbuoi9.data.local.UserEntity
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.RegisterForm
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class RoomDatabaseHelper(database: AppDatabase) : BaseDatabaseHelper {
    private val userDao = database.userDao()
    private val categoryDao = database.categoryDao()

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
}
