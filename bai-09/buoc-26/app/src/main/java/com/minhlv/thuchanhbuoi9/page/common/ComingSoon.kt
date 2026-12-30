@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Nội dung tạm cho các mục chưa làm
@Composable
fun ComingSoon(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CupertinoText("Coming soon", color = CupertinoTheme.colorScheme.secondaryLabel)
    }
}
