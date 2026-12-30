package com.minhlv.shopui.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Profile
import com.minhlv.shopui.data.emailError
import com.minhlv.shopui.data.nameError
import com.minhlv.shopui.data.phoneError
import com.minhlv.shopui.data.sampleProfile

@Composable
fun ProfileForm(
    profile: Profile,
    onSave: (Profile) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf(profile.name) }
    var email by rememberSaveable { mutableStateOf(profile.email) }
    var phone by rememberSaveable { mutableStateOf(profile.phone) }
    // Chỉ báo lỗi sau khi người dùng bấm Save lần đầu
    var submitted by rememberSaveable { mutableStateOf(false) }

    val errors = listOf(nameError(name), emailError(email), phoneError(phone))

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FormField(
            label = "Full name",
            value = name,
            onValueChange = { name = it },
            error = if (submitted) errors[0] else null
        )
        FormField(
            label = "Email",
            value = email,
            onValueChange = { email = it },
            error = if (submitted) errors[1] else null,
            keyboardType = KeyboardType.Email
        )
        FormField(
            label = "Phone",
            value = phone,
            onValueChange = { input -> phone = input.filter { it.isDigit() }.take(10) },
            error = if (submitted) errors[2] else null,
            keyboardType = KeyboardType.Phone,
            imeAction = ImeAction.Done
        )
        Button(
            onClick = {
                submitted = true
                if (errors.all { it == null }) {
                    onSave(Profile(name.trim(), email.trim(), phone))
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Save") }
    }
}

@Composable
private fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        isError = error != null,
        supportingText = { error?.let { Text(it) } },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction)
    )
}

@Preview(showBackground = true)
@Composable
private fun ProfileFormPreview() {
    MaterialTheme { ProfileForm(sampleProfile, onSave = {}) }
}
