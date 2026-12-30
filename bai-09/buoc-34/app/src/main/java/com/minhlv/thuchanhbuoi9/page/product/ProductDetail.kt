@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.product

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.local.RatingEntity
import com.minhlv.thuchanhbuoi9.data.viewmodel.CartViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.ProductViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.RatingViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.rememberCartViewModel
import com.minhlv.thuchanhbuoi9.page.cart.CartButton
import com.minhlv.thuchanhbuoi9.page.cart.MessageBanner
import com.minhlv.thuchanhbuoi9.page.cart.QuantityStepper
import com.minhlv.thuchanhbuoi9.page.common.ProductDescription
import com.minhlv.thuchanhbuoi9.page.common.ProductInfo
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.filled.Star
import io.github.robinpcrd.cupertino.icons.outlined.CartBadgePlus
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.icons.outlined.Star
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionItem
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemOrange
import io.github.robinpcrd.cupertino.theme.systemRed
import java.util.Locale

// Kiểm tra số lượng muốn mua; trả về null nếu hợp lệ
private fun validateQuantity(quantity: Int?, stock: Int, inCart: Int): String? = when {
    stock == 0 -> "Out of stock"
    quantity == null || quantity < 1 -> "Quantity must be at least 1"
    quantity > stock -> "Quantity cannot exceed stock ($stock)"
    quantity + inCart > stock ->
        "You have $inCart in cart, you can add at most ${stock - inCart} more"
    else -> null
}

@Composable
fun ProductDetail(
    productId: Int,
    userId: Int,
    onBack: () -> Unit,
    onOpenCart: () -> Unit,
    productViewModel: ProductViewModel = viewModel(),
    categoryViewModel: CategoryViewModel = viewModel(),
    cartViewModel: CartViewModel = rememberCartViewModel(),
    ratingViewModel: RatingViewModel = viewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    val categories by categoryViewModel.categories.collectAsStateWithLifecycle()
    val moreImages by remember(productId) { productViewModel.images(productId) }
        .collectAsStateWithLifecycle(initialValue = emptyList())
    val lines by cartViewModel.lines.collectAsStateWithLifecycle()
    val message by cartViewModel.message.collectAsStateWithLifecycle()
    val ratings by remember(productId) { ratingViewModel.ratings(productId) }
        .collectAsStateWithLifecycle(initialValue = emptyList())
    var quantityText by rememberSaveable { mutableStateOf("1") }

    val product = products?.find { it.id == productId }
    val category = categories?.find { it.id == product?.catId }
    val inCart = lines?.find { it.product.id == productId }?.quantity ?: 0

    Box(modifier = Modifier.fillMaxSize()) {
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
                        // Giỏ hàng ở góc trên bên phải
                        CartButton(lines?.sumOf { it.quantity } ?: 0, onOpenCart)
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
                val error = validateQuantity(quantityText.toIntOrNull(), product.stock, inCart)

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .consumeWindowInsets(innerPadding)
                        .imePadding()
                        .verticalScroll(rememberScrollState())
                ) {
                    ProductInfo(product, category, moreImages)
                    RatingSection(ratings, userId) { stars ->
                        ratingViewModel.rate(userId, productId, stars)
                    }
                    CupertinoSection(title = { CupertinoText("Quantity") }) {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            QuantityStepper(
                                value = quantityText,
                                onValueChange = { quantityText = it },
                                max = product.stock
                            )
                        }
                    }
                    error?.let {
                        CupertinoText(
                            it,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = CupertinoColors.systemRed
                        )
                    }
                    CupertinoButton(
                        onClick = {
                            val quantity = quantityText.toIntOrNull()
                            if (quantity != null && error == null) {
                                cartViewModel.add(product, quantity)
                                quantityText = "1"
                            }
                        },
                        enabled = error == null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.CartBadgePlus,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        CupertinoText("Add to Cart")
                    }
                    ProductDescription(product)
                }
            }
        }
        MessageBanner(
            message = message,
            onDismiss = { cartViewModel.clearMessage() },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
        )
    }
}

// Điểm trung bình và 5 nút sao để người dùng đánh giá
@Composable
private fun RatingSection(
    ratings: List<RatingEntity>,
    userId: Int,
    onRate: (Int) -> Unit
) {
    val mine = ratings.find { it.userId == userId }?.stars ?: 0
    val summary = if (ratings.isEmpty()) {
        "No ratings yet"
    } else {
        String.format(
            Locale.US, "%.1f / 5 (%d)",
            ratings.map { it.stars }.average(), ratings.size
        )
    }

    CupertinoSection(title = { CupertinoText("Rating") }) {
        SectionItem(trailingContent = { CupertinoText(summary) }) {
            CupertinoText("Average")
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            for (star in 1..5) {
                val filled = star <= mine
                // Sao được chọn phóng to nhẹ
                val scale by animateFloatAsState(if (filled) 1.2f else 1f, label = "star")
                CupertinoIconButton(onClick = { onRate(star) }) {
                    CupertinoIcon(
                        if (filled) CupertinoIcons.Filled.Star
                        else CupertinoIcons.Outlined.Star,
                        contentDescription = "$star stars",
                        modifier = Modifier.size(28.dp).scale(scale),
                        tint = if (filled) CupertinoColors.systemOrange
                        else CupertinoTheme.colorScheme.secondaryLabel
                    )
                }
            }
        }
    }
}
