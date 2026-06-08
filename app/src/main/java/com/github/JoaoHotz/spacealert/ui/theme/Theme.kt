package com.github.JoaoHotz.spacealert.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SpaceColorScheme = darkColorScheme(
    primary = SpaceAccent,
    onPrimary = SpaceNavy,
    background = SpaceNavy,
    onBackground = SpaceWhite,
    surface = SpaceCardBg,
    onSurface = SpaceWhite,
    secondary = SpaceMidBlue,
    onSecondary = SpaceWhite
)

@Composable
fun SpaceAlertTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpaceColorScheme,
        content = content
    )
}