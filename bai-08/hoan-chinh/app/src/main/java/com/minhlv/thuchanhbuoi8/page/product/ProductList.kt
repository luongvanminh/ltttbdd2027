package com.minhlv.thuchanhbuoi8.page.product

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi8.R
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.data.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductList(
    modifier: Modifier = Modifier,
    onAdd: () -> Unit,
    onEdit: (ProductModel) -> Unit,
    onDetail: (ProductModel) -> Unit,
    productViewModel: ProductViewModel = viewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    var isGrid by rememberSaveable { mutableStateOf(false) }
    // id của sản phẩm đang chờ xác nhận xóa (null: không có)
    var deleteId by rememberSaveable { mutableStateOf<Int?>(null) }

    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = { Text("Product List") },
                actions = {
                    IconButton(onClick = { isGrid = !isGrid }) {
                        Icon(
                            painterResource(
                                if (isGrid) R.drawable.ic_view_list
                                else R.drawable.ic_grid_view
                            ),
                            contentDescription =
                                if (isGrid) "Switch to List View" else "Switch to Grid View"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) {
                Icon(
                    painterResource(R.drawable.ic_add),
                    contentDescription = "Add New Product"
                )
            }
        }
    ) { innerPadding ->
        val contentModifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(8.dp)
        val list = products

        when {
            list == null -> Box(contentModifier, contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            isGrid -> ProductGrid(list, onDetail, onEdit, { deleteId = it.id }, contentModifier)
            else -> ProductListView(list, onDetail, onEdit, { deleteId = it.id }, contentModifier)
        }
    }

    val productToDelete = products?.find { it.id == deleteId }
    if (productToDelete != null) {
        ConfirmDeleteDialog(
            name = productToDelete.name,
            onConfirm = {
                productToDelete.id?.let { productViewModel.delete(it) }
                deleteId = null
            },
            onDismiss = { deleteId = null }
        )
    }
}

@Composable
private fun ConfirmDeleteDialog(
    name: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete product") },
        text = { Text("Delete \"$name\"?") },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("Delete", color = Color.Red) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun ProductListView(
    products: List<ProductModel>,
    onDetail: (ProductModel) -> Unit,
    onEdit: (ProductModel) -> Unit,
    onDelete: (ProductModel) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(products) { product ->
            Card {
                ListItem(
                    modifier = Modifier.clickable { onDetail(product) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    leadingContent = {
                        ProductImage(
                            url = product.img,
                            modifier = Modifier.size(40.dp).clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    },
                    headlineContent = { Text(product.name) },
                    supportingContent = { Text("Price: \$${product.price}") },
                    trailingContent = {
                        Row {
                            IconButton(onClick = { onDelete(product) }) {
                                Icon(
                                    painterResource(R.drawable.ic_delete),
                                    contentDescription = "Delete",
                                    tint = Color.Red
                                )
                            }
                            IconButton(onClick = { onEdit(product) }) {
                                Icon(
                                    painterResource(R.drawable.ic_edit),
                                    contentDescription = "Edit"
                                )
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun ProductGrid(
    products: List<ProductModel>,
    onDetail: (ProductModel) -> Unit,
    onEdit: (ProductModel) -> Unit,
    onDelete: (ProductModel) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(products) { product ->
            Card(
                onClick = { onDetail(product) },
                modifier = Modifier.aspectRatio(3f / 4f)
            ) {
                Column {
                    ProductImage(
                        url = product.img,
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        contentScale = ContentScale.Crop
                    )
                    Text(
                        text = product.name,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 8.dp, top = 8.dp, end = 8.dp)
                    )
                    Text(
                        text = "Price: \$${product.price}",
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(onClick = { onDelete(product) }) {
                            Icon(
                                painterResource(R.drawable.ic_delete),
                                contentDescription = "Delete",
                                tint = Color.Red
                            )
                        }
                        IconButton(onClick = { onEdit(product) }) {
                            Icon(
                                painterResource(R.drawable.ic_edit),
                                contentDescription = "Edit"
                            )
                        }
                    }
                }
            }
        }
    }
}
