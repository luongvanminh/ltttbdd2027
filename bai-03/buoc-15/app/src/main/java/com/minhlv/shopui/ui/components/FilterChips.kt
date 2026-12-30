package com.minhlv.shopui.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.categories

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoryChips(
    selected: Set<String>,
    onToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.forEach { c ->
            FilterChip(
                selected = c in selected,
                onClick = { onToggle(c) },
                label = { Text(c) }
            )
        }
    }
}

@Preview(widthDp = 220, showBackground = true)
@Composable
private fun CategoryChipsPreview() {
    MaterialTheme {
        var selected by remember { mutableStateOf(setOf("Shoes")) }
        CategoryChips(
            selected = selected,
            onToggle = { c -> selected = if (c in selected) selected - c else selected + c },
            modifier = Modifier.padding(8.dp)
        )
    }
}
