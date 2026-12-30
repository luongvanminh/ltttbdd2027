package com.minhlv.shopui.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun StatsGrid(modifier: Modifier = Modifier) {
    Grid(
        modifier = modifier,
        config = {
            repeat(2) { column(140.dp) }
            repeat(2) { row(80.dp) }
        }
    ) {
        StatTile("Orders", "12")
        StatTile("Wishlist", "7")
        StatTile("Reviews", "4")
        StatTile("Points", "320")
    }
}

@Composable
fun StatTile(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.Center) {
            Text(value, style = MaterialTheme.typography.titleLarge)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StatsGridPreview() {
    MaterialTheme { StatsGrid(Modifier.padding(16.dp)) }
}
