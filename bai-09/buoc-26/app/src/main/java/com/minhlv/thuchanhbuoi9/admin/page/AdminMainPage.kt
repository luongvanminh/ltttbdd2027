package com.minhlv.thuchanhbuoi9.admin.page

import androidx.compose.runtime.Composable
import com.minhlv.thuchanhbuoi9.admin.page.category.AdminCategoryList
import com.minhlv.thuchanhbuoi9.admin.page.product.AdminProductList
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.page.common.AccountScreen
import com.minhlv.thuchanhbuoi9.page.common.TabScaffold

// Màn hình chính của khu quản trị
@Composable
fun AdminMainPage(
    user: UserModel,
    onAddCategory: () -> Unit,
    onEditCategory: (CategoryModel) -> Unit,
    onAddProduct: () -> Unit,
    onEditProduct: (ProductModel) -> Unit,
    onProductDetail: (ProductModel) -> Unit
) {
    TabScaffold { index ->
        when (index) {
            0 -> AdminHomeScreen(user)
            1 -> AdminCategoryList(onAdd = onAddCategory, onEdit = onEditCategory)
            2 -> AdminProductList(
                onAdd = onAddProduct,
                onEdit = onEditProduct,
                onDetail = onProductDetail
            )
            else -> AccountScreen(user)
        }
    }
}
