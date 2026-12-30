@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.minhlv.thuchanhbuoi9.data.model.CartLine
import com.minhlv.thuchanhbuoi9.data.viewmodel.CartViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.rememberCartViewModel
import com.minhlv.thuchanhbuoi9.page.common.ProductImage
import com.minhlv.thuchanhbuoi9.page.common.SwipeRevealItem
import io.github.robinpcrd.cupertino.CupertinoActivityIndicator
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoSurface
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Cart
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.icons.outlined.Creditcard
import io.github.robinpcrd.cupertino.icons.outlined.Minus
import io.github.robinpcrd.cupertino.icons.outlined.Plus
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemRed

@Composable
fun CartScreen(
    onBack: () -> Unit,
    onCheckout: () -> Unit,
    cartViewModel: CartViewModel = rememberCartViewModel()
) {
    val lines by cartViewModel.lines.collectAsStateWithLifecycle()
    val list = lines
    val total = list.orEmpty().sumOf { it.subtotal }
    // id sản phẩm của dòng đang mở (null: không có)
    var openId by remember { mutableStateOf<Int?>(null) }
    // Không cho thanh toán nếu giỏ trống hoặc có sản phẩm vượt tồn kho
    val canCheckout = !list.isNullOrEmpty() &&
        list.all { it.quantity <= it.product.stock }

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Cart") },
                navigationIcon = {
                    CupertinoIconButton(onClick = onBack) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.ChevronBackward,
                            contentDescription = "Back"
                        )
                    }
                },
                isTranslucent = false
            )
        },
        bottomBar = {
            if (!list.isNullOrEmpty()) {
                CartSummary(total, canCheckout, onCheckout)
            }
        }
    ) { innerPadding ->
        val contentModifier = Modifier.fillMaxSize().padding(innerPadding)
        when {
            list == null -> Box(contentModifier, contentAlignment = Alignment.Center) {
                CupertinoActivityIndicator()
            }
            list.isEmpty() -> Column(
                modifier = contentModifier,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CupertinoIcon(
                    CupertinoIcons.Outlined.Cart,
                    contentDescription = null,
                    modifier = Modifier.size(72.dp),
                    tint = CupertinoTheme.colorScheme.secondaryLabel
                )
                CupertinoText("Your cart is empty")
            }
            else -> LazyColumn(
                modifier = contentModifier,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(list, key = { it.product.id ?: 0 }) { line ->
                    val productId = line.product.id ?: 0
                    // Vuốt sang trái mới hiện nút xóa. Không truyền onEdit nên không có nút sửa
                    SwipeRevealItem(
                        isOpen = openId == productId,
                        onOpenChange = { open -> openId = if (open) productId else null },
                        onDelete = {
                            openId = null
                            cartViewModel.remove(productId)
                        },
                        // Các dòng còn lại trượt mượt khi xóa một dòng
                        modifier = Modifier.animateItem()
                    ) {
                        CartItem(
                            line = line,
                            onChange = { cartViewModel.setQuantity(productId, it) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CartItem(
    line: CartLine,
    onChange: (Int) -> Unit
) {
    val product = line.product

    CupertinoSurface(
        modifier = Modifier.fillMaxWidth(),
        shape = CupertinoTheme.shapes.medium,
        color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductImage(
                url = product.img,
                modifier = Modifier.size(56.dp).clip(CupertinoTheme.shapes.small),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                CupertinoText(product.name, style = CupertinoTheme.typography.headline)
                CupertinoText(
                    "\$${product.price} × ${line.quantity} = \$${line.subtotal}",
                    color = CupertinoTheme.colorScheme.secondaryLabel
                )
                if (line.quantity > product.stock) {
                    CupertinoText(
                        "Only ${product.stock} left in stock",
                        color = CupertinoColors.systemRed
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Số lượng luôn nằm trong khoảng 1..tồn kho
                    CupertinoIconButton(
                        onClick = { onChange(minOf(line.quantity - 1, product.stock)) },
                        enabled = line.quantity > 1
                    ) {
                        CupertinoIcon(CupertinoIcons.Outlined.Minus, contentDescription = "Decrease")
                    }
                    CupertinoText(
                        line.quantity.toString(),
                        modifier = Modifier.padding(horizontal = 12.dp),
                        style = CupertinoTheme.typography.headline
                    )
                    CupertinoIconButton(
                        onClick = { onChange(line.quantity + 1) },
                        enabled = line.quantity < product.stock
                    ) {
                        CupertinoIcon(CupertinoIcons.Outlined.Plus, contentDescription = "Increase")
                    }
                }
            }
        }
    }
}

// Tổng tiền và nút thanh toán ở cuối màn hình
@Composable
private fun CartSummary(total: Int, canCheckout: Boolean, onCheckout: () -> Unit) {
    CupertinoSurface(
        modifier = Modifier.fillMaxWidth(),
        color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
    ) {
        Column(
            modifier = Modifier
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            CupertinoText("Total: \$$total", style = CupertinoTheme.typography.title2)
            Spacer(Modifier.height(12.dp))
            CupertinoButton(
                onClick = onCheckout,
                enabled = canCheckout,
                modifier = Modifier.fillMaxWidth()
            ) {
                CupertinoIcon(
                    CupertinoIcons.Outlined.Creditcard,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                CupertinoText("Checkout")
            }
        }
    }
}
