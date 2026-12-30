@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.model.RegisterForm
import com.minhlv.thuchanhbuoi9.data.model.formatDate
import com.minhlv.thuchanhbuoi9.data.viewmodel.AuthViewModel
import io.github.robinpcrd.cupertino.CupertinoActivityIndicator
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoButtonDefaults
import io.github.robinpcrd.cupertino.CupertinoDatePicker
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoSegmentedControl
import io.github.robinpcrd.cupertino.CupertinoSegmentedControlTab
import io.github.robinpcrd.cupertino.CupertinoSurface
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Calendar
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.rememberCupertinoDatePickerState
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionTextField
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemRed

private val genders = listOf("Male", "Female", "Other")

@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    var username by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var fullName by rememberSaveable { mutableStateOf("") }
    var gender by rememberSaveable { mutableStateOf(genders.first()) }
    var birthDate by rememberSaveable { mutableStateOf<Long?>(null) }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Register") },
                navigationIcon = {
                    CupertinoIconButton(onClick = onBack) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.ChevronBackward,
                            contentDescription = "Back"
                        )
                    }
                },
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
                .verticalScroll(rememberScrollState())
        ) {
            CupertinoSection(title = { CupertinoText("Account") }) {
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
                PasswordField(
                    value = confirm,
                    hint = "Confirm password",
                    visible = showPassword,
                    onToggle = { showPassword = !showPassword }
                ) { confirm = it }
            }
            CupertinoSection(title = { CupertinoText("Personal information") }) {
                SectionTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    placeholder = { CupertinoText("Full name") },
                    singleLine = true
                )
                // Chọn giới tính
                CupertinoSegmentedControl(
                    selectedTabIndex = genders.indexOf(gender),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    genders.forEach { item ->
                        CupertinoSegmentedControlTab(
                            onClick = { gender = item },
                            isSelected = gender == item
                        ) {
                            CupertinoText(item)
                        }
                    }
                }
                // Chọn ngày sinh bằng hộp thoại
                CupertinoButton(
                    onClick = { showDatePicker = true },
                    modifier = Modifier.fillMaxWidth(),
                    colors = CupertinoButtonDefaults.plainButtonColors()
                ) {
                    CupertinoIcon(CupertinoIcons.Outlined.Calendar, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    CupertinoText(
                        birthDate?.let { "Date of birth: ${formatDate(it)}" }
                            ?: "Select date of birth"
                    )
                }
            }
            CupertinoSection(title = { CupertinoText("Contact") }) {
                SectionTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { CupertinoText("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true
                )
                SectionTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    placeholder = { CupertinoText("Phone number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true
                )
                SectionTextField(
                    value = address,
                    onValueChange = { address = it },
                    placeholder = { CupertinoText("Address") },
                    maxLines = 3
                )
            }
            uiState.message?.let {
                CupertinoText(
                    it,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = CupertinoColors.systemRed
                )
            }
            CupertinoButton(
                onClick = {
                    authViewModel.register(
                        RegisterForm(
                            username = username,
                            password = password,
                            confirm = confirm,
                            fullName = fullName,
                            gender = gender,
                            birthDate = birthDate,
                            email = email,
                            phone = phone,
                            address = address
                        )
                    )
                },
                enabled = !uiState.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                if (uiState.isLoading) {
                    CupertinoActivityIndicator()
                } else {
                    CupertinoText("Register")
                }
            }
        }
    }

    if (showDatePicker) {
        BirthDateDialog(
            initial = birthDate,
            onDismiss = { showDatePicker = false },
            onSelect = {
                birthDate = it
                showDatePicker = false
            }
        )
    }
}

// Hộp thoại chọn ngày sinh kiểu bánh xe của iOS
@Composable
private fun BirthDateDialog(
    initial: Long?,
    onDismiss: () -> Unit,
    onSelect: (Long) -> Unit
) {
    // Ghi đầy đủ java.util.Calendar để không lẫn với biểu tượng Calendar
    val thisYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
    val state = rememberCupertinoDatePickerState(
        // Mặc định là 01/01/2000 (mili giây)
        initialSelectedDateMillis = initial ?: 946_684_800_000L,
        yearRange = 1920..thisYear
    )

    Dialog(onDismissRequest = onDismiss) {
        CupertinoSurface(
            shape = CupertinoTheme.shapes.large,
            color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CupertinoDatePicker(state = state)
                Spacer(Modifier.height(12.dp))
                CupertinoButton(onClick = { onSelect(state.selectedDateMillis) }) {
                    CupertinoText("Done")
                }
            }
        }
    }
}
