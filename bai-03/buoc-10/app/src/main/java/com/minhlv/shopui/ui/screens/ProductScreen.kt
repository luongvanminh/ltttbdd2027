package com.minhlv.shopui.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.sampleProducts
import com.minhlv.shopui.ui.components.ProductListView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(onProduct: (Product) -> Unit) {
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Products") }) }
    ) { innerPadding ->
        ProductListView(
            products = sampleProducts,
            onClick = onProduct,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
