@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.robinpcrd.cupertino.CupertinoActivityIndicator
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi

// Vòng tải đặt giữa vùng trống
@Composable
fun LoadingBox(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CupertinoActivityIndicator()
    }
}
