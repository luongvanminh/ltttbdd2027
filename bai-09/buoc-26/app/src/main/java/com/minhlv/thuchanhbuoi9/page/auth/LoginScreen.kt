@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.AuthViewModel
import io.github.robinpcrd.cupertino.CupertinoActivityIndicator
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoButtonDefaults
import io.github.robinpcrd.cupertino.CupertinoDropdownMenu
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.MenuPickerAction
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.filled.PersonCropCircle
import io.github.robinpcrd.cupertino.icons.outlined.Eye
import io.github.robinpcrd.cupertino.icons.outlined.EyeSlash
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionDropdownMenu
import io.github.robinpcrd.cupertino.section.SectionScope
import io.github.robinpcrd.cupertino.section.SectionTextField
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemRed

// Các vai trò cho phép chọn khi đăng nhập: giá trị lưu -> chữ hiển thị
private val roles = listOf(
    UserModel.ROLE_USER to "User",
    UserModel.ROLE_ADMIN to "Admin"
)

@Composable
fun LoginScreen(
    onRegister: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    var username by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var role by rememberSaveable { mutableStateOf(UserModel.ROLE_USER) }
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Login") },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CupertinoIcon(
                CupertinoIcons.Filled.PersonCropCircle,
                contentDescription = null,
                modifier = Modifier.padding(top = 24.dp).size(96.dp),
                tint = CupertinoTheme.colorScheme.accent
            )
            CupertinoSection {
                SectionTextField(
                    value = username,
                    onValueChange = { username = it },
                    placeholder = { CupertinoText("Username") },
                    singleLine = true
                )
                PasswordField(
                    value = password,
                    hint = "Password",
                    visible = showPassword,
                    onToggle = { showPassword = !showPassword }
                ) { password = it }
                RoleDropdown(role) { role = it }
            }
            uiState.message?.let {
                CupertinoText(
                    it,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = CupertinoColors.systemRed
                )
            }
            CupertinoButton(
                onClick = { authViewModel.login(username, password, role) },
                enabled = !uiState.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                if (uiState.isLoading) {
                    CupertinoActivityIndicator()
                } else {
                    CupertinoText("Login")
                }
            }
            CupertinoButton(
                onClick = onRegister,
                enabled = !uiState.isLoading,
                colors = CupertinoButtonDefaults.plainButtonColors()
            ) {
                CupertinoText("Create a new account")
            }
        }
    }
}

// Danh sách thả xuống chọn vai trò
@Composable
private fun SectionScope.RoleDropdown(role: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    SectionDropdownMenu(
        onClick = { expanded = true },
        selectedLabel = {
            CupertinoText(roles.first { it.first == role }.second)
        },
        title = { CupertinoText("Role") }
    ) { menuPadding ->
        CupertinoDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            paddingValues = menuPadding
        ) {
            roles.forEach { (value, label) ->
                MenuPickerAction(
                    isSelected = value == role,
                    onClick = {
                        onSelect(value)
                        expanded = false
                    }
                ) {
                    CupertinoText(label)
                }
            }
        }
    }
}

// Ô nhập mật khẩu có nút ẩn/hiện, dùng chung cho đăng nhập và đăng ký
@Composable
fun SectionScope.PasswordField(
    value: String,
    hint: String,
    visible: Boolean,
    onToggle: () -> Unit,
    onValueChange: (String) -> Unit
) {
    SectionTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { CupertinoText(hint) },
        singleLine = true,
        visualTransformation =
            if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        trailingIcon = {
            CupertinoIconButton(onClick = onToggle) {
                CupertinoIcon(
                    if (visible) CupertinoIcons.Outlined.EyeSlash
                    else CupertinoIcons.Outlined.Eye,
                    contentDescription =
                        if (visible) "Hide password" else "Show password"
                )
            }
        }
    )
}
