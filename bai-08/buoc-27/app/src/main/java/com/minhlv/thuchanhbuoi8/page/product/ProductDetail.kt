package com.minhlv.thuchanhbuoi8.page.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi8.R
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi8.data.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetail(
    productId: Int,
    onBack: () -> Unit,
    onEdit: (ProductModel) -> Unit,
    productViewModel: ProductViewModel = viewModel(),
    categoryViewModel: CategoryViewModel = viewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    val categories by categoryViewModel.categories.collectAsStateWithLifecycle()
    val product = products?.find { it.id == productId }
    val category = categories?.find { it.id == product?.catId }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Product Detail") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_back), contentDescription = "Back")
                    }
                },
                actions = {
                    if (product != null) {
                        IconButton(onClick = { onEdit(product) }) {
                            Icon(painterResource(R.drawable.ic_edit), contentDescription = "Edit")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        if (product == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Product not found")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ProductImage(product.img, Modifier.fillMaxWidth().height(260.dp))
                Text(product.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Price: \$${product.price}",
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Category: ${category?.let { "${it.id} - ${it.name}" } ?: "N/A"}")
                Text(product.desc.ifBlank { "No description" })
            }
        }
    }
}
