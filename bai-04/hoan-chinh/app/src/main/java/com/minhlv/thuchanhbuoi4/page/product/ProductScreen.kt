package com.minhlv.thuchanhbuoi4.page.product

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.minhlv.thuchanhbuoi4.conf.TitleStyle
import com.minhlv.thuchanhbuoi4.data.model.Product
import com.minhlv.thuchanhbuoi4.data.provider.ProductProvider

@Composable
fun ProductScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val products by produceState(initialValue = emptyList<Product>()) {
        value = ProductProvider(context).loadData()
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Product list", style = TitleStyle)
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(products) { product ->
                ItemProductView(product)
            }
        }
    }
}
