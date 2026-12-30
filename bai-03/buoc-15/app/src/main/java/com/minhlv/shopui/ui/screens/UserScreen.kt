package com.minhlv.shopui.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Profile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(profile: Profile, onEdit: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("User") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ListItem(
                headlineContent = { Text(profile.name) },
                supportingContent = { Text("${profile.email}\n${profile.phone}") },
                leadingContent = { Icon(Icons.Default.Person, contentDescription = null) }
            )
            OutlinedButton(
                onClick = onEdit,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) { Text("Edit profile") }
        }
    }
}
