package com.minhlv.shopui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.sampleProducts

@Composable
fun CategoryList(
    onClick: (Product) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    val grouped = remember { sampleProducts.groupBy { it.category }.toSortedMap() }
    LazyColumn(modifier = modifier, contentPadding = contentPadding) {
        grouped.forEach { (category, list) ->
            stickyHeader(key = category) {
                Text(
                    text = category,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.titleSmall
                )
            }
            items(list, key = { it.id }) { p ->
                ListItem(
                    modifier = Modifier.clickable { onClick(p) },
                    headlineContent = { Text(p.name) },
                    supportingContent = { Text("$%.2f".format(p.price)) },
                    leadingContent = {
                        ProductImage(p, Modifier.size(40.dp), showBadge = false)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 500)
@Composable
private fun CategoryListPreview() {
    MaterialTheme { CategoryList(onClick = {}) }
}
