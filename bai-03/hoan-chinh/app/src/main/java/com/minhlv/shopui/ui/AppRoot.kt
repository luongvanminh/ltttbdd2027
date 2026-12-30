package com.minhlv.shopui.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.Profile
import com.minhlv.shopui.data.sampleProfile
import com.minhlv.shopui.ui.screens.CategoryScreen
import com.minhlv.shopui.ui.screens.EditProfileScreen
import com.minhlv.shopui.ui.screens.HomeScreen
import com.minhlv.shopui.ui.screens.OnboardingScreen
import com.minhlv.shopui.ui.screens.OrdersScreen
import com.minhlv.shopui.ui.screens.ProductDetailScreen
import com.minhlv.shopui.ui.screens.ProductScreen
import com.minhlv.shopui.ui.screens.UserScreen
import kotlinx.coroutines.launch

enum class Dest(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Default.Home),
    Category("Category", Icons.Default.Category),
    Products("Products", Icons.Default.ShoppingBag),
    User("User", Icons.Default.Person)
}

@Composable
fun AppRoot() {
    var showOnboarding by rememberSaveable { mutableStateOf(true) }
    var current by rememberSaveable { mutableStateOf(Dest.Home) }
    var profile by remember { mutableStateOf(sampleProfile) }
    var editing by rememberSaveable { mutableStateOf(false) }
    var detail by remember { mutableStateOf<Product?>(null) }
    var showOrders by rememberSaveable { mutableStateOf(false) }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val product = detail

    when {
        showOnboarding -> OnboardingScreen { showOnboarding = false }
        product != null -> ProductDetailScreen(product) { detail = null }
        showOrders -> OrdersScreen { showOrders = false }
        editing -> EditProfileScreen(
            profile = profile,
            onSave = { profile = it; editing = false },
            onBack = { editing = false }
        )
        else -> ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    Text(
                        text = "ShopUI Lab",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                    NavigationDrawerItem(
                        label = { Text("My Orders") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            showOrders = true
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("About") },
                        selected = false,
                        onClick = { scope.launch { drawerState.close() } }
                    )
                }
            }
        ) {
            MainScaffold(
                current = current,
                onSelect = { current = it },
                profile = profile,
                onProduct = { detail = it },
                onMenu = { scope.launch { drawerState.open() } },
                onOrders = { showOrders = true },
                onEdit = { editing = true }
            )
        }
    }
}

@Composable
private fun MainScaffold(
    current: Dest,
    onSelect: (Dest) -> Unit,
    profile: Profile,
    onProduct: (Product) -> Unit,
    onMenu: () -> Unit,
    onOrders: () -> Unit,
    onEdit: () -> Unit
) {
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            Dest.entries.forEach { d ->
                item(
                    selected = d == current,
                    onClick = { onSelect(d) },
                    icon = { Icon(d.icon, contentDescription = null) },
                    label = { Text(d.label) }
                )
            }
        }
    ) {
        CurrentScreen(current, profile, onProduct, onMenu, onOrders, onEdit)
    }
}

@Composable
private fun CurrentScreen(
    current: Dest,
    profile: Profile,
    onProduct: (Product) -> Unit,
    onMenu: () -> Unit,
    onOrders: () -> Unit,
    onEdit: () -> Unit
) {
    when (current) {
        Dest.Home -> HomeScreen(onProduct = onProduct, onMenu = onMenu)
        Dest.Category -> CategoryScreen(onProduct = onProduct)
        Dest.Products -> ProductScreen(onProduct = onProduct, columns = rememberGridColumns())
        Dest.User -> UserScreen(profile = profile, onOrders = onOrders, onEdit = onEdit)
    }
}
