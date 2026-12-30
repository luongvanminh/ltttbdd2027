@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CartViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.ProductViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.rememberCartViewModel
import com.minhlv.thuchanhbuoi9.page.cart.CartButton
import com.minhlv.thuchanhbuoi9.page.cart.MessageBanner
import com.minhlv.thuchanhbuoi9.page.common.ProductGrid
import com.minhlv.thuchanhbuoi9.page.common.ProductRow
import com.minhlv.thuchanhbuoi9.page.common.ProductSwitcher
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.CartBadgePlus
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun ProductList(
    onDetail: (ProductModel) -> Unit,
    onOpenCart: () -> Unit,
    productViewModel: ProductViewModel = viewModel(),
    cartViewModel: CartViewModel = rememberCartViewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    val lines by cartViewModel.lines.collectAsStateWithLifecycle()
    val message by cartViewModel.message.collectAsStateWithLifecycle()

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = {
            MessageBanner(message, onDismiss = { cartViewModel.clearMessage() })
        },
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Product List") },
                // Giỏ hàng ở góc trên bên phải
                actions = {
                    CartButton(lines?.sumOf { it.quantity } ?: 0, onOpenCart)
                },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        ProductSwitcher(
            products = products,
            modifier = Modifier.padding(innerPadding),
            list = { shown ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(shown, key = { it.id ?: 0 }) { product ->
                        ProductRow(product, onClick = { onDetail(product) }) {
                            AddToCartButton(product) { cartViewModel.add(product) }
                        }
                    }
                }
            },
            grid = { shown ->
                ProductGrid(shown, onClick = onDetail) { product ->
                    AddToCartButton(product) { cartViewModel.add(product) }
                }
            }
        )
    }
}

// Nút thêm một sản phẩm vào giỏ; hết hàng thì bị mờ
@Composable
private fun AddToCartButton(product: ProductModel, onClick: () -> Unit) {
    CupertinoIconButton(onClick = onClick, enabled = product.stock > 0) {
        CupertinoIcon(
            CupertinoIcons.Outlined.CartBadgePlus,
            contentDescription = "Add to cart"
        )
    }
}
