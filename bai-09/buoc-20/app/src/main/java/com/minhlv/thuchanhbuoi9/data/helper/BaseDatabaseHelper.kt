package com.minhlv.thuchanhbuoi9.data.helper

import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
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
}
