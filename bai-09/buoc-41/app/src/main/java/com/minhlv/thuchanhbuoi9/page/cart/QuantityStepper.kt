@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.cart

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoTextField
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Minus
import io.github.robinpcrd.cupertino.icons.outlined.Plus
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Nút bớt, ô nhập số lượng và nút thêm
@Composable
fun QuantityStepper(
    value: String,
    onValueChange: (String) -> Unit,
    max: Int,
    modifier: Modifier = Modifier
) {
    val quantity = value.toIntOrNull() ?: 0

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        CupertinoIconButton(
            onClick = { onValueChange(minOf(quantity - 1, max).toString()) },
            enabled = quantity > 1
        ) {
            CupertinoIcon(CupertinoIcons.Outlined.Minus, contentDescription = "Decrease")
        }
        CupertinoTextField(
            value = value,
            onValueChange = { text -> onValueChange(text.filter { it.isDigit() }.take(6)) },
            modifier = Modifier.width(72.dp),
            textStyle = CupertinoTheme.typography.headline.copy(textAlign = TextAlign.Center),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        CupertinoIconButton(
            onClick = { onValueChange((quantity + 1).toString()) },
            enabled = quantity < max
        ) {
            CupertinoIcon(CupertinoIcons.Outlined.Plus, contentDescription = "Increase")
        }
    }
}
