package com.minhlv.thuchanhbuoi9.page

import androidx.compose.runtime.Composable
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.page.category.CategoryList
import com.minhlv.thuchanhbuoi9.page.common.AccountScreen
import com.minhlv.thuchanhbuoi9.page.common.TabScaffold
import com.minhlv.thuchanhbuoi9.page.order.OrderSection
import com.minhlv.thuchanhbuoi9.page.product.ProductList

// Màn hình chính của người dùng
@Composable
fun MainPage(
    user: UserModel,
    onProductDetail: (ProductModel) -> Unit,
    onOpenCart: () -> Unit,
    onOpenOrders: () -> Unit
) {
    TabScaffold { index ->
        when (index) {
            0 -> HomeScreen(user)
            1 -> CategoryList()
            2 -> ProductList(onDetail = onProductDetail, onOpenCart = onOpenCart)
            else -> AccountScreen(
                user = user,
                extraContent = { OrderSection(onOpenOrders) }
            )
        }
    }
}
