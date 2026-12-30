package com.minhlv.shopui.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.Profile
import com.minhlv.shopui.data.sampleProfile
import com.minhlv.shopui.ui.screens.CategoryScreen
import com.minhlv.shopui.ui.screens.EditProfileScreen
import com.minhlv.shopui.ui.screens.HomeScreen
import com.minhlv.shopui.ui.screens.OrdersScreen
import com.minhlv.shopui.ui.screens.ProductDetailScreen
import com.minhlv.shopui.ui.screens.ProductScreen
import com.minhlv.shopui.ui.screens.UserScreen

enum class Dest(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Default.Home),
    Category("Category", Icons.Default.Category),
    Products("Products", Icons.Default.ShoppingBag),
    User("User", Icons.Default.Person)
}

@Composable
fun AppRoot() {
    var current by rememberSaveable { mutableStateOf(Dest.Home) }
    var profile by remember { mutableStateOf(sampleProfile) }
    var editing by rememberSaveable { mutableStateOf(false) }
    var detail by remember { mutableStateOf<Product?>(null) }
    var showOrders by rememberSaveable { mutableStateOf(false) }
    val product = detail

    when {
        product != null -> ProductDetailScreen(product) { detail = null }
        showOrders -> OrdersScreen { showOrders = false }
        editing -> EditProfileScreen(
            profile = profile,
            onSave = { profile = it; editing = false },
            onBack = { editing = false }
        )
        else -> MainScaffold(
            current = current,
            onSelect = { current = it },
            profile = profile,
            onProduct = { detail = it },
            onOrders = { showOrders = true },
            onEdit = { editing = true }
        )
    }
}

@Composable
private fun MainScaffold(
    current: Dest,
    onSelect: (Dest) -> Unit,
    profile: Profile,
    onProduct: (Product) -> Unit,
    onOrders: () -> Unit,
    onEdit: () -> Unit
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                Dest.entries.forEach { d ->
                    NavigationBarItem(
                        selected = d == current,
                        onClick = { onSelect(d) },
                        icon = { Icon(d.icon, contentDescription = null) },
                        label = { Text(d.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)) {
            CurrentScreen(current, profile, onProduct, onOrders, onEdit)
        }
    }
}

@Composable
private fun CurrentScreen(
    current: Dest,
    profile: Profile,
    onProduct: (Product) -> Unit,
    onOrders: () -> Unit,
    onEdit: () -> Unit
) {
    when (current) {
        Dest.Home -> HomeScreen(onProduct = onProduct, onMenu = {})
        Dest.Category -> CategoryScreen(onProduct = onProduct)
        Dest.Products -> ProductScreen(onProduct = onProduct, columns = GridCells.Fixed(2))
        Dest.User -> UserScreen(profile = profile, onOrders = onOrders, onEdit = onEdit)
    }
}
