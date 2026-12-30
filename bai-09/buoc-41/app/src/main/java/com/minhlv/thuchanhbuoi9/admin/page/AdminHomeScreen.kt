@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.admin.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.filled.House
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun AdminHomeScreen(user: UserModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CupertinoIcon(
            CupertinoIcons.Filled.House,
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = CupertinoTheme.colorScheme.accent
        )
        CupertinoText(
            "Admin page",
            style = CupertinoTheme.typography.largeTitle,
            color = CupertinoTheme.colorScheme.accent
        )
        Spacer(Modifier.height(16.dp))
        CupertinoText("Hello, ${user.fullName}")
    }
}
