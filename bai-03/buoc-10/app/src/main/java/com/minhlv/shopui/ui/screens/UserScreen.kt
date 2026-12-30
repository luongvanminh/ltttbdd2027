package com.minhlv.shopui.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("User") }) }
    ) { innerPadding ->
        ListItem(
            modifier = Modifier.padding(innerPadding),
            headlineContent = { Text("Lương Văn Minh") },
            supportingContent = { Text("minh@example.com") },
            leadingContent = { Icon(Icons.Default.Person, contentDescription = null) }
        )
    }
}
