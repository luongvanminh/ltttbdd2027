package com.minhlv.thuchanhbuoi8

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.page.MainPage
import com.minhlv.thuchanhbuoi8.page.category.CategoryAdd
import com.minhlv.thuchanhbuoi8.page.product.ProductAdd
import com.minhlv.thuchanhbuoi8.page.product.ProductDetail
import kotlinx.serialization.Serializable

@Serializable
data object MainKey : NavKey

@Serializable
data class CategoryAddKey(val category: CategoryModel? = null) : NavKey

@Serializable
data class ProductAddKey(val product: ProductModel? = null) : NavKey

@Serializable
data class ProductDetailKey(val productId: Int) : NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(MainKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    NavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<MainKey> {
                MainPage(
                    onAddCategory = { backStack.add(CategoryAddKey()) },
                    onEditCategory = { backStack.add(CategoryAddKey(it)) },
                    onAddProduct = { backStack.add(ProductAddKey()) },
                    onEditProduct = { backStack.add(ProductAddKey(it)) },
                    onProductDetail = { product ->
                        product.id?.let { backStack.add(ProductDetailKey(it)) }
                    }
                )
            }
            entry<CategoryAddKey> { key ->
                CategoryAdd(category = key.category, onClose = goBack)
            }
            entry<ProductAddKey> { key ->
                ProductAdd(product = key.product, onClose = goBack)
            }
            entry<ProductDetailKey> { key ->
                ProductDetail(
                    productId = key.productId,
                    onBack = goBack,
                    onEdit = { backStack.add(ProductAddKey(it)) }
                )
            }
        }
    )
}
