@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import io.github.robinpcrd.cupertino.CupertinoSurface
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Một dòng danh mục
@Composable
fun CategoryRow(
    category: CategoryModel,
    modifier: Modifier = Modifier
) {
    CupertinoSurface(
        modifier = modifier.fillMaxWidth(),
        color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(CupertinoTheme.colorScheme.systemGroupedBackground, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                CupertinoText(category.id.toString(), style = CupertinoTheme.typography.headline)
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                CupertinoText(category.name, style = CupertinoTheme.typography.headline)
                Spacer(Modifier.height(4.dp))
                CupertinoText(
                    category.desc,
                    style = CupertinoTheme.typography.subhead,
                    color = CupertinoTheme.colorScheme.secondaryLabel
                )
            }
        }
    }
}
