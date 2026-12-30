package com.minhlv.myshop.page

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.R
import com.minhlv.myshop.ui.theme.MyShopTheme

@OptIn(ExperimentalMaterial3Api::class)   // MỚI (bỏ nếu IDE không báo cần)
@Composable
fun HomeHeader(
    userName: String,
    cartCount: Int,                  // MỚI
    onCartClick: () -> Unit,         // MỚI
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,          // căn trục phụ
        horizontalArrangement = Arrangement.spacedBy(12.dp)      // sắp xếp trục chính
    ) {
        // Box xếp chồng: vòng tròn nền + chữ cái đầu ở giữa
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = userName.firstOrNull()?.uppercase() ?: "?",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleMedium
            )
        }
        // weight(1f): chiếm hết chỗ còn lại, đẩy các phần tử sau (giỏ hàng) về mép phải
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.greeting, userName),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(R.string.home_page),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        // MỚI: giữ chuột/nhấn giữ biểu tượng để xem gợi ý
        TooltipBox(
            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
            tooltip = { PlainTooltip { Text("Giỏ hàng") } },
            state = rememberTooltipState()
        ) {
            IconButton(onClick = onCartClick) {
                BadgedBox(
                    badge = {
                        if (cartCount > 0) {
                            Badge { Text(if (cartCount > 99) "99+" else "$cartCount") }
                        }
                    }
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Giỏ hàng")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeHeaderPreview() {
    MyShopTheme { Surface { HomeHeader("Minh", cartCount = 3, onCartClick = {}, modifier = Modifier.padding(16.dp)) } }
}
