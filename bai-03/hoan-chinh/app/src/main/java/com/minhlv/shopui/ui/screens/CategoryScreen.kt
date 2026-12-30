package com.minhlv.shopui.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.ui.components.CategoryList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(onProduct: (Product) -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Category") }) }
    ) { innerPadding ->
        CategoryList(onClick = onProduct, contentPadding = innerPadding)
    }
}
