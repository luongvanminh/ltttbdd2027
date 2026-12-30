@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.minhlv.thuchanhbuoi9.data.model.OrderModel
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CartViewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.rememberCartViewModel
import io.github.robinpcrd.cupertino.CupertinoAlertDialog
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoDropdownMenu
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.MenuPickerAction
import io.github.robinpcrd.cupertino.default
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.CheckmarkCircle
import io.github.robinpcrd.cupertino.icons.outlined.ChevronBackward
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionDropdownMenu
import io.github.robinpcrd.cupertino.section.SectionItem
import io.github.robinpcrd.cupertino.section.SectionScope
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Hình thức thanh toán (chọn bằng danh sách thả xuống)
enum class PaymentMethod(val label: String) {
    CASH("Cash on delivery"),
    BANK("Bank transfer"),
    CARD("Credit card"),
    WALLET("E-wallet")
}

// Phương thức vận chuyển (chọn bằng radio button) và phí vận chuyển
enum class ShippingMethod(val label: String, val fee: Int) {
    STANDARD("Standard delivery", 2),
    EXPRESS("Express delivery", 5),
    PICKUP("Pick up at store", 0)
}

@Composable
fun CheckoutScreen(
    user: UserModel,
    onBack: () -> Unit,
    onDone: () -> Unit,
    cartViewModel: CartViewModel = rememberCartViewModel()
) {
    val lines by cartViewModel.lines.collectAsStateWithLifecycle()
    var payment by rememberSaveable { mutableStateOf(PaymentMethod.CASH) }
    var shipping by rememberSaveable { mutableStateOf(ShippingMethod.STANDARD) }
    var isPlacing by remember { mutableStateOf(false) }
    // Kết quả đặt hàng (null: chưa đặt)
    var result by rememberSaveable { mutableStateOf<String?>(null) }
    var success by rememberSaveable { mutableStateOf(false) }

    val list = lines.orEmpty()
    val subtotal = list.sumOf { it.subtotal }       // tiền hàng
    val total = subtotal + shipping.fee             // tiền phải trả

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Checkout") },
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
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            CupertinoSection(title = { CupertinoText("Order") }) {
                list.forEach { line ->
                    SectionItem(
                        trailingContent = { CupertinoText("\$${line.subtotal}") }
                    ) {
                        CupertinoText("${line.product.name} × ${line.quantity}")
                    }
                }
            }
            CupertinoSection(title = { CupertinoText("Delivery to") }) {
                SectionItem {
                    Column {
                        CupertinoText(user.fullName, style = CupertinoTheme.typography.headline)
                        CupertinoText(user.phone.ifBlank { "No phone number" })
                        CupertinoText(user.address.ifBlank { "No address" })
                    }
                }
            }
            CupertinoSection(title = { CupertinoText("Shipping method") }) {
                Column(modifier = Modifier.selectableGroup()) {
                    ShippingMethod.entries.forEach { method ->
                        ShippingOption(
                            method = method,
                            selected = shipping == method,
                            onSelect = { shipping = method }
                        )
                    }
                }
            }
            CupertinoSection(title = { CupertinoText("Payment method") }) {
                PaymentDropdown(payment) { payment = it }
            }
            CupertinoSection(title = { CupertinoText("Total") }) {
                SectionItem(trailingContent = { CupertinoText("\$$subtotal") }) {
                    CupertinoText("Subtotal")
                }
                SectionItem(trailingContent = { CupertinoText("\$${shipping.fee}") }) {
                    CupertinoText("Shipping fee")
                }
                SectionItem(
                    trailingContent = {
                        CupertinoText("\$$total", style = CupertinoTheme.typography.title2)
                    }
                ) {
                    CupertinoText("Amount to pay", style = CupertinoTheme.typography.headline)
                }
            }
            CupertinoButton(
                onClick = {
                    isPlacing = true
                    // Lập nội dung thông báo trước khi giỏ hàng bị xóa
                    val summary = "Amount: \$$total\n" +
                        "Payment: ${payment.label}\n" +
                        "Shipping: ${shipping.label}"
                    // Thông tin đơn hàng cần lưu
                    val order = OrderModel(
                        userId = user.id,
                        createdAt = System.currentTimeMillis(),
                        receiverName = user.fullName,
                        phone = user.phone,
                        address = user.address,
                        payment = payment.label,
                        shipping = shipping.label,
                        shippingFee = shipping.fee,
                        subtotal = subtotal
                    )
                    cartViewModel.checkout(order) { ok ->
                        isPlacing = false
                        success = ok
                        result = if (ok) summary
                        else "Some products are out of stock. Please check your cart."
                    }
                },
                enabled = list.isNotEmpty() && !isPlacing,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                CupertinoIcon(
                    CupertinoIcons.Outlined.CheckmarkCircle,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                CupertinoText("Place order")
            }
        }
    }

    result?.let { message ->
        val close: () -> Unit = {
            result = null
            if (success) onDone() else onBack()
        }
        CupertinoAlertDialog(
            onDismissRequest = close,
            title = { CupertinoText(if (success) "Order placed" else "Order failed") },
            message = { CupertinoText(message) }
        ) {
            default(onClick = close) { CupertinoText("OK") }
        }
    }
}

// Một dòng chọn phương thức vận chuyển
@Composable
private fun ShippingOption(
    method: ShippingMethod,
    selected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onSelect, role = Role.RadioButton)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // RadioButton của Material 3 (Compose Cupertino không có radio button)
        RadioButton(
            selected = selected,
            onClick = null,         // cả dòng đã bấm được
            colors = RadioButtonDefaults.colors(
                selectedColor = CupertinoTheme.colorScheme.accent,
                unselectedColor = CupertinoTheme.colorScheme.secondaryLabel
            )
        )
        Spacer(Modifier.width(12.dp))
        CupertinoText(method.label, modifier = Modifier.weight(1f))
        CupertinoText(if (method.fee == 0) "Free" else "\$${method.fee}")
    }
}

// Danh sách thả xuống chọn hình thức thanh toán
@Composable
private fun SectionScope.PaymentDropdown(
    selected: PaymentMethod,
    onSelect: (PaymentMethod) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    SectionDropdownMenu(
        onClick = { expanded = true },
        selectedLabel = { CupertinoText(selected.label) },
        title = { CupertinoText("Payment") }
    ) { menuPadding ->
        CupertinoDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            paddingValues = menuPadding
        ) {
            PaymentMethod.entries.forEach { method ->
                MenuPickerAction(
                    isSelected = method == selected,
                    onClick = {
                        onSelect(method)
                        expanded = false
                    }
                ) {
                    CupertinoText(method.label)
                }
            }
        }
    }
}
