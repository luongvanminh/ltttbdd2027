package com.minhlv.thuchanhbuoi9.admin

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import com.minhlv.thuchanhbuoi9.admin.page.AdminMainPage
import com.minhlv.thuchanhbuoi9.admin.page.category.AdminCategoryAdd
import com.minhlv.thuchanhbuoi9.admin.page.order.AdminOrderDetail
import com.minhlv.thuchanhbuoi9.admin.page.product.AdminProductAdd
import com.minhlv.thuchanhbuoi9.admin.page.product.AdminProductDetail
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.notification.OpenOrderFromNotification
import com.minhlv.thuchanhbuoi9.page.common.AnimatedNavDisplay
import com.minhlv.thuchanhbuoi9.page.common.slideUp
import kotlinx.serialization.Serializable

// Điều hướng của khu quản trị
@Serializable
data object AdminMainKey : NavKey

@Serializable
data class CategoryEditKey(val category: CategoryModel? = null) : NavKey

@Serializable
data class ProductEditKey(val product: ProductModel? = null) : NavKey

@Serializable
data class AdminProductDetailKey(val productId: Int) : NavKey

@Serializable
data class AdminOrderDetailKey(val orderId: Int) : NavKey

@Composable
fun AdminNavigation(user: UserModel) {
    val backStack = rememberNavBackStack(AdminMainKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    // Bấm vào thông báo đơn hàng: mở màn hình chi tiết
    OpenOrderFromNotification { orderId ->
        val key = AdminOrderDetailKey(orderId)
        backStack.remove(key)       // tránh có hai màn hình trùng nhau
        backStack.add(key)
    }

    AnimatedNavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<AdminMainKey> {
                AdminMainPage(
                    user = user,
                    onAddCategory = { backStack.add(CategoryEditKey()) },
                    onEditCategory = { backStack.add(CategoryEditKey(it)) },
                    onAddProduct = { backStack.add(ProductEditKey()) },
                    onEditProduct = { backStack.add(ProductEditKey(it)) },
                    onProductDetail = { product ->
                        product.id?.let { backStack.add(AdminProductDetailKey(it)) }
                    }
                )
            }
            entry<CategoryEditKey>(metadata = slideUp) { key ->
                AdminCategoryAdd(category = key.category, onClose = goBack)
            }
            entry<ProductEditKey>(metadata = slideUp) { key ->
                AdminProductAdd(product = key.product, onClose = goBack)
            }
            entry<AdminProductDetailKey> { key ->
                AdminProductDetail(
                    productId = key.productId,
                    onBack = goBack,
                    onEdit = { backStack.add(ProductEditKey(it)) }
                )
            }
            entry<AdminOrderDetailKey> { key ->
                AdminOrderDetail(orderId = key.orderId, adminId = user.id, onBack = goBack)
            }
        }
    )
}
