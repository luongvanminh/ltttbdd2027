package com.minhlv.shopui.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.sampleProducts

@Composable
fun ProductListView(
    products: List<Product>,
    onClick: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(products, key = { it.id }) { p ->
            ProductCard(p, onClick = { onClick(p) })
        }
    }
}

@Preview(showBackground = true, heightDp = 500)
@Composable
private fun ProductViewsPreview() {
    MaterialTheme {
        ProductListView(sampleProducts, onClick = {})
    }
}
