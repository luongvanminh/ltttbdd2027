@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.admin.page.product

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.ProductViewModel
import com.minhlv.thuchanhbuoi9.page.common.ProductDescription
import com.minhlv.thuchanhbuoi9.page.common.ProductInfo
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.icons.outlined.SquareAndPencil
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun AdminProductDetail(
    productId: Int,
    onBack: () -> Unit,
    onEdit: (ProductModel) -> Unit,
    productViewModel: ProductViewModel = viewModel(),
    categoryViewModel: CategoryViewModel = viewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    val categories by categoryViewModel.categories.collectAsStateWithLifecycle()
    val moreImages by remember(productId) { productViewModel.images(productId) }
        .collectAsStateWithLifecycle(initialValue = emptyList())

    val product = products?.find { it.id == productId }
    val category = categories?.find { it.id == product?.catId }

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Product Detail") },
                navigationIcon = {
                    CupertinoIconButton(onClick = onBack) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.ChevronBackward,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (product != null) {
                        CupertinoIconButton(onClick = { onEdit(product) }) {
                            CupertinoIcon(
                                CupertinoIcons.Outlined.SquareAndPencil,
                                contentDescription = "Edit"
                            )
                        }
                    }
                },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        if (product == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CupertinoText("Product not found")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
            ) {
                ProductInfo(product, category, moreImages)
                ProductDescription(product)
            }
        }
    }
}
