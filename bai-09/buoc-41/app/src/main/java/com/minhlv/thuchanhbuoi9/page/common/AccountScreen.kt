@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.data.model.formatDate
import com.minhlv.thuchanhbuoi9.data.viewmodel.AuthViewModel
import io.github.robinpcrd.cupertino.CupertinoAlertDialog
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoButtonDefaults
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.cancel
import io.github.robinpcrd.cupertino.destructive
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.filled.PersonCropCircle
import io.github.robinpcrd.cupertino.icons.outlined.RectanglePortraitAndArrowForward
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionItem
import io.github.robinpcrd.cupertino.section.SectionScope
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun AccountScreen(
    user: UserModel,
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = viewModel(),
    extraContent: @Composable () -> Unit = {}       // phần thêm riêng của từng khu
) {
    var confirmLogout by rememberSaveable { mutableStateOf(false) }

    CupertinoScaffold(
        modifier = modifier,
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("My Account") },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CupertinoIcon(
                CupertinoIcons.Filled.PersonCropCircle,
                contentDescription = null,
                modifier = Modifier.padding(top = 16.dp).size(96.dp),
                tint = CupertinoTheme.colorScheme.accent
            )
            CupertinoText(user.fullName, style = CupertinoTheme.typography.title2)
            CupertinoText(
                "Role: ${user.role}",
                color = CupertinoTheme.colorScheme.secondaryLabel
            )
            CupertinoSection(title = { CupertinoText("Profile") }) {
                InfoRow("Username", user.username)
                InfoRow("Gender", user.gender)
                InfoRow("Date of birth", formatDate(user.birthDate))
                InfoRow("Email", user.email)
                InfoRow("Phone", user.phone)
                InfoRow("Address", user.address)
            }
            extraContent()
            CupertinoButton(
                onClick = { confirmLogout = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CupertinoButtonDefaults.tintedButtonColors()
            ) {
                CupertinoIcon(
                    CupertinoIcons.Outlined.RectanglePortraitAndArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                CupertinoText("Logout")
            }
        }
    }

    if (confirmLogout) {
        CupertinoAlertDialog(
            onDismissRequest = { confirmLogout = false },
            title = { CupertinoText("Logout") },
            message = { CupertinoText("Do you want to logout?") }
        ) {
            cancel(onClick = { confirmLogout = false }) { CupertinoText("Cancel") }
            destructive(onClick = { authViewModel.logout() }) { CupertinoText("Logout") }
        }
    }
}

@Composable
private fun SectionScope.InfoRow(label: String, value: String) {
    SectionItem {
        Column {
            CupertinoText(
                label,
                style = CupertinoTheme.typography.footnote,
                color = CupertinoTheme.colorScheme.secondaryLabel
            )
            CupertinoText(value.ifBlank { "N/A" })
        }
    }
}
