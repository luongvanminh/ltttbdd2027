package com.minhlv.shopui.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ProductTags(modifier: Modifier = Modifier) {
    FlexBox(
        modifier = modifier,
        config = {
            wrap(FlexWrap.Wrap)
            gap(8.dp)
        }
    ) {
        listOf("New", "Sale", "Free ship", "Top rated").forEach {
            AssistChip(onClick = {}, label = { Text(it) })
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductSpecs(modifier: Modifier = Modifier) {
    FlowColumn(
        modifier = modifier.heightIn(max = 120.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        maxItemsInEachColumn = 2
    ) {
        listOf("Brand: ShopUI", "Color: Blue", "Size: M", "Origin: VN")
            .forEach { Text(it) }
    }
}

@Preview(widthDp = 260, showBackground = true)
@Composable
private fun TagsAndSpecsPreview() {
    MaterialTheme {
        Column(Modifier.padding(16.dp)) {
            ProductTags()
            ProductSpecs(Modifier.padding(top = 12.dp))
        }
    }
}
