package com.minhlv.thuchanhbuoi9.data.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi9.admin.data.AdminSeeder
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.helper.SessionManager
import com.minhlv.thuchanhbuoi9.data.model.RegisterForm
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.notification.Notifier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val message: String? = null
)

class AuthViewModel : ViewModel() {
    private val database = DatabaseService.instance

    // true: đang chuẩn bị dữ liệu lúc mở ứng dụng
    private val _isChecking = MutableStateFlow(true)
    val isChecking: StateFlow<Boolean> = _isChecking.asStateFlow()

    private val _user = MutableStateFlow<UserModel?>(null)
    val user: StateFlow<UserModel?> = _user.asStateFlow()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            // Tạo sẵn tài khoản admin nếu chưa có (xem admin/data/AdminSeeder.kt)
            AdminSeeder.createDefaultAdmin(database)
            val id = SessionManager.currentUserId()
            if (id != null) _user.value = database.user(id)
            _isChecking.value = false
        }
    }

    // role: vai trò chọn trong danh sách thả xuống ở màn hình đăng nhập
    fun login(username: String, password: String, role: String) {
        val name = username.trim()
        if (name.isEmpty() || password.isEmpty()) {
            _uiState.value = AuthUiState(message = "Please enter username and password")
            return
        }
        authenticate("Wrong username, password or role") {
            // Đúng mật khẩu nhưng chọn sai vai trò thì cũng không cho vào
            database.login(name, password)?.takeIf { it.role == role }
        }
    }

    fun register(form: RegisterForm) {
        val data = form.copy(
            username = form.username.trim(),
            fullName = form.fullName.trim(),
            email = form.email.trim(),
            phone = form.phone.trim(),
            address = form.address.trim()
        )
        val error = validate(data)
        if (error != null) {
            _uiState.value = AuthUiState(message = error)
            return
        }
        authenticate("Username already exists") {
            // Tài khoản đăng ký ở ứng dụng luôn là người dùng thường
            database.createAccount(data, UserModel.ROLE_USER)
                ?.also { Notifier.registered(it) }     // thông báo đăng ký thành công
        }
    }

    // Trả về thông báo lỗi đầu tiên, null nếu dữ liệu hợp lệ
    private fun validate(form: RegisterForm): String? {
        val birthDate = form.birthDate
        return when {
            form.username.length < 3 || form.username.contains(" ") ->
                "Username must have at least 3 characters and no spaces"
            form.password.length < 6 -> "Password must have at least 6 characters"
            form.password != form.confirm -> "Passwords do not match"
            form.fullName.isEmpty() -> "Please enter your full name"
            birthDate == null -> "Please select your date of birth"
            birthDate >= System.currentTimeMillis() -> "Date of birth must be in the past"
            !Patterns.EMAIL_ADDRESS.matcher(form.email).matches() -> "Invalid email"
            !form.phone.matches(Regex("0\\d{9}")) ->
                "Phone number must have 10 digits and start with 0"
            form.address.isEmpty() -> "Please enter your address"
            else -> null
        }
    }

    fun logout() {
        SessionManager.clear()
        _uiState.value = AuthUiState()
        _user.value = null
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    private fun authenticate(errorMessage: String, action: suspend () -> UserModel?) {
        if (_uiState.value.isLoading) return
        _uiState.value = AuthUiState(isLoading = true)
        viewModelScope.launch {
            val result = action()
            if (result == null) {
                _uiState.value = AuthUiState(message = errorMessage)
            } else {
                SessionManager.save(result.id)
                _uiState.value = AuthUiState()
                _user.value = result
            }
        }
    }
}
