package com.minhlv.thuchanhbuoi6.page.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi6.data.data.ReadData
import com.minhlv.thuchanhbuoi6.data.model.ProductModel
import com.minhlv.thuchanhbuoi6.data.model.ProductViewModel

@Composable
fun ProductList(
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel = viewModel()
) {
    val context = LocalContext.current
    val products by produceState(initialValue = emptyList<ProductModel>()) {
        value = ReadData(context).loadData()
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(products) { product ->
            ItemProductView(
                product = product,
                onAdd = { productViewModel.addToCart(product) }
            )
        }
    }
}
