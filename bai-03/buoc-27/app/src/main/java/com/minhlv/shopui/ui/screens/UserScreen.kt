package com.minhlv.shopui.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.minhlv.shopui.data.Profile
import com.minhlv.shopui.ui.components.UserContent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(profile: Profile, onOrders: () -> Unit, onEdit: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("User") }) }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            UserContent(profile, onEdit, Modifier.weight(1f))
            ListItem(
                modifier = Modifier.clickable(onClick = onOrders),
                headlineContent = { Text("My Orders") },
                leadingContent = { Icon(Icons.Default.ShoppingBag, contentDescription = null) },
                trailingContent = {
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                }
            )
        }
    }
}
