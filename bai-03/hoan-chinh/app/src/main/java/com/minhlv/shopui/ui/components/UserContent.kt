package com.minhlv.shopui.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Profile
import com.minhlv.shopui.data.sampleProfile

@Composable
fun UserContent(
    profile: Profile,
    onEdit: () -> Unit,
    modifier: Modifier = Modifier
) {
    var notify by remember { mutableStateOf(true) }
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProfileHeader(profile.name, profile.email, onEdit)
        StatsGrid(Modifier.padding(horizontal = 16.dp))
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Orders", "Wishlist", "Addresses", "Payments", "Coupons", "Help")
                .forEach { AssistChip(onClick = {}, label = { Text(it) }) }
        }
        ListItem(
            overlineContent = { Text("SETTINGS") },
            headlineContent = { Text("Notifications") },
            supportingContent = { Text("Order updates and promotions") },
            trailingContent = { Switch(checked = notify, onCheckedChange = { notify = it }) }
        )
        ListItem(
            headlineContent = { Text("Language") },
            supportingContent = { Text("English") },
            trailingContent = {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
            }
        )
    }
}

@Preview(showBackground = true, heightDp = 640)
@Composable
private fun UserContentPreview() {
    MaterialTheme { UserContent(sampleProfile, onEdit = {}) }
}
