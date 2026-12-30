@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.admin.page.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.admin.viewmodel.AdminProductViewModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.ProductViewModel
import com.minhlv.thuchanhbuoi9.page.common.ProductGrid
import com.minhlv.thuchanhbuoi9.page.common.ProductRow
import com.minhlv.thuchanhbuoi9.page.common.ProductSwitcher
import com.minhlv.thuchanhbuoi9.page.common.SwipeRevealItem
import io.github.robinpcrd.cupertino.CupertinoAlertDialog
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.cancel
import io.github.robinpcrd.cupertino.destructive
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Plus
import io.github.robinpcrd.cupertino.icons.outlined.SquareAndPencil
import io.github.robinpcrd.cupertino.icons.outlined.Trash
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemRed

@Composable
fun AdminProductList(
    onAdd: () -> Unit,
    onEdit: (ProductModel) -> Unit,
    onDetail: (ProductModel) -> Unit,
    productViewModel: ProductViewModel = viewModel(),
    adminViewModel: AdminProductViewModel = viewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    // id của sản phẩm đang chờ xác nhận xóa (null: không có)
    var deleteId by rememberSaveable { mutableStateOf<Int?>(null) }

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Manage Products") },
                actions = {
                    CupertinoIconButton(onClick = onAdd) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.Plus,
                            contentDescription = "Add New Product"
                        )
                    }
                },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        ProductSwitcher(
            products = products,
            modifier = Modifier.padding(innerPadding),
            list = { shown ->
                AdminProductRows(shown, onDetail, onEdit, onDelete = { deleteId = it.id })
            },
            grid = { shown ->
                ProductGrid(shown, onClick = onDetail) { product ->
                    CupertinoIconButton(onClick = { deleteId = product.id }) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.Trash,
                            contentDescription = "Delete",
                            tint = CupertinoColors.systemRed
                        )
                    }
                    CupertinoIconButton(onClick = { onEdit(product) }) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.SquareAndPencil,
                            contentDescription = "Edit"
                        )
                    }
                }
            }
        )
    }

    val productToDelete = products?.find { it.id == deleteId }
    if (productToDelete != null) {
        ConfirmDeleteDialog(
            name = productToDelete.name,
            onConfirm = {
                productToDelete.id?.let { adminViewModel.delete(it) }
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
    CupertinoAlertDialog(
        onDismissRequest = onDismiss,
        title = { CupertinoText("Delete product") },
        message = { CupertinoText("Delete \"$name\"?") }
    ) {
        cancel(onClick = onDismiss) { CupertinoText("Cancel") }
        destructive(onClick = onConfirm) { CupertinoText("Delete") }
    }
}

// Dạng danh sách: vuốt sang trái để hiện nút Sửa, Xóa
@Composable
private fun AdminProductRows(
    products: List<ProductModel>,
    onDetail: (ProductModel) -> Unit,
    onEdit: (ProductModel) -> Unit,
    onDelete: (ProductModel) -> Unit
) {
    // id của dòng đang mở nút Sửa, Xóa (null: không có dòng nào mở)
    var openId by remember { mutableStateOf<Int?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // key giúp trạng thái vuốt đi đúng theo từng sản phẩm
        items(products, key = { it.id ?: 0 }) { product ->
            SwipeRevealItem(
                isOpen = openId == product.id,
                onOpenChange = { open -> openId = if (open) product.id else null },
                onEdit = {
                    openId = null
                    onEdit(product)
                },
                onDelete = {
                    openId = null
                    onDelete(product)       // vẫn hỏi xác nhận trước khi xóa
                }
            ) {
                // Đang có dòng mở thì bấm để đóng, ngược lại xem chi tiết
                ProductRow(
                    product = product,
                    onClick = { if (openId != null) openId = null else onDetail(product) }
                )
            }
        }
    }
}
