package com.minhlv.thuchanhbuoi9

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.notification.OpenOrderFromNotification
import com.minhlv.thuchanhbuoi9.page.MainPage
import com.minhlv.thuchanhbuoi9.page.cart.CartScreen
import com.minhlv.thuchanhbuoi9.page.cart.CheckoutScreen
import com.minhlv.thuchanhbuoi9.page.common.AnimatedNavDisplay
import com.minhlv.thuchanhbuoi9.page.common.slideUp
import com.minhlv.thuchanhbuoi9.page.order.OrderDetail
import com.minhlv.thuchanhbuoi9.page.order.OrderList
import com.minhlv.thuchanhbuoi9.page.product.ProductDetail
import kotlinx.serialization.Serializable

// Điều hướng của khu người dùng
@Serializable
data object MainKey : NavKey

@Serializable
data class ProductDetailKey(val productId: Int) : NavKey

@Serializable
data object CartKey : NavKey

@Serializable
data object CheckoutKey : NavKey

@Serializable
data object OrderListKey : NavKey

@Serializable
data class OrderDetailKey(val orderId: Int) : NavKey

@Composable
fun AppNavigation(user: UserModel) {
    val backStack = rememberNavBackStack(MainKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    // Bấm vào thông báo đơn hàng: mở màn hình chi tiết
    OpenOrderFromNotification { orderId ->
        val key = OrderDetailKey(orderId)
        backStack.remove(key)       // tránh có hai màn hình trùng nhau
        backStack.add(key)
    }

    AnimatedNavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<MainKey> {
                MainPage(
                    user = user,
                    onProductDetail = { product ->
                        product.id?.let { backStack.add(ProductDetailKey(it)) }
                    },
                    onOpenCart = { backStack.add(CartKey) },
                    onOpenOrders = { backStack.add(OrderListKey) }
                )
            }
            entry<ProductDetailKey> { key ->
                ProductDetail(
                    productId = key.productId,
                    userId = user.id,
                    onBack = goBack,
                    onOpenCart = { backStack.add(CartKey) }
                )
            }
            entry<CartKey> {
                CartScreen(onBack = goBack, onCheckout = { backStack.add(CheckoutKey) })
            }
            entry<CheckoutKey>(metadata = slideUp) {
                CheckoutScreen(
                    user = user,
                    onBack = goBack,
                    onDone = {
                        // Đặt hàng xong: quay về màn hình chính
                        while (backStack.size > 1) backStack.removeLastOrNull()
                    }
                )
            }
            entry<OrderListKey> {
                OrderList(
                    onBack = goBack,
                    onDetail = { backStack.add(OrderDetailKey(it)) }
                )
            }
            entry<OrderDetailKey> { key ->
                OrderDetail(orderId = key.orderId, onBack = goBack)
            }
        }
    )
}
