package com.minhlv.shopui.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.window.core.layout.WindowSizeClass

@Composable
fun ManualNavigation(
    current: Dest,
    onSelect: (Dest) -> Unit,
    content: @Composable () -> Unit
) {
    val compact = !currentWindowAdaptiveInfoV2().windowSizeClass
        .isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)

    if (compact) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    Dest.entries.forEach { d ->
                        NavigationBarItem(
                            selected = d == current,
                            onClick = { onSelect(d) },
                            icon = { Icon(d.icon, contentDescription = null) },
                            label = { Text(d.label) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)) {
                content()
            }
        }
    } else {
        Row(Modifier.fillMaxSize()) {
            NavigationRail {
                Dest.entries.forEach { d ->
                    NavigationRailItem(
                        selected = d == current,
                        onClick = { onSelect(d) },
                        icon = { Icon(d.icon, contentDescription = null) },
                        label = { Text(d.label) }
                    )
                }
            }
            Box(Modifier.weight(1f)) { content() }
        }
    }
}
