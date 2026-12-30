package com.minhlv.thuchanhbuoi6.page

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi6.R
import com.minhlv.thuchanhbuoi6.data.model.ProductViewModel
import com.minhlv.thuchanhbuoi6.page.product.ProductCart
import com.minhlv.thuchanhbuoi6.page.product.ProductList

private data class NavItem(val label: String, @DrawableRes val icon: Int)

private val navItems = listOf(
    NavItem("Home", R.drawable.ic_home),
    NavItem("Product", R.drawable.ic_list),
    NavItem("Cart", R.drawable.ic_shopping_bag)
)

private val SelectedColor = Color(0xFF2296F3)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPage() {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ViewModel") },
                actions = {
                    // Nhấn icon giỏ hàng để chuyển sang tab Cart
                    CartAction(onClick = { selectedIndex = 2 })
                }
            )
        },
        bottomBar = {
            NavigationBar {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(painterResource(item.icon), contentDescription = null) },
                        label = { Text(item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SelectedColor,
                            selectedTextColor = SelectedColor
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (selectedIndex) {
            0 -> HomeScreen(contentModifier)
            1 -> ProductList(contentModifier)
            else -> ProductCart(contentModifier)
        }
    }
}

@Composable
private fun CartAction(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(end = 15.dp)
            .size(width = 32.dp, height = 40.dp)
    ) {
        Icon(
            painterResource(R.drawable.ic_shopping_bag),
            contentDescription = "Cart",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .size(24.dp)
        )
        CartBadge(modifier = Modifier.align(Alignment.TopCenter))
    }
}

// Chỉ hàm này đọc state (tương tự Consumer)
@Composable
private fun CartBadge(
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel = viewModel()
) {
    val cart by productViewModel.cart.collectAsStateWithLifecycle()
    CartCounter(count = cart.size.toString(), modifier = modifier)
}
