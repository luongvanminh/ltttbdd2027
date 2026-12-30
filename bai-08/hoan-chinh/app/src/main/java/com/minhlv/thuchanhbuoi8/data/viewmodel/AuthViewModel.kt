package com.minhlv.thuchanhbuoi8.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.minhlv.thuchanhbuoi8.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi8.data.helper.SessionManager
import com.minhlv.thuchanhbuoi8.data.model.UserModel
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

    private val _user = MutableStateFlow(SessionManager.currentUser())
    val user: StateFlow<UserModel?> = _user.asStateFlow()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(username: String, password: String) {
        val name = username.trim()
        if (name.isEmpty() || password.isEmpty()) {
            _uiState.value = AuthUiState(message = "Please enter username and password")
            return
        }
        authenticate("Wrong username or password") {
            database.login(name, password)
        }
    }

    fun register(username: String, password: String, confirm: String) {
        val name = username.trim()
        val error = when {
            name.length < 3 -> "Username must have at least 3 characters"
            password.length < 6 -> "Password must have at least 6 characters"
            password != confirm -> "Passwords do not match"
            else -> null
        }
        if (error != null) {
            _uiState.value = AuthUiState(message = error)
            return
        }
        authenticate("Username already exists") {
            database.register(name, password)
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
                SessionManager.save(result)
                _uiState.value = AuthUiState()
                _user.value = result
            }
        }
    }
}
