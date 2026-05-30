package com.example.firebasecloudmessaging.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun SpaceNotificationTheme(content: @Composable () -> Unit) {
    val colorScheme = darkColorScheme(
        primary = GalacticPurple,
        secondary = ElectricBlue,
        background = DeepSpace,
        surface = DarkSurface,
        onPrimary = StarWhite,
        onSecondary = DeepSpace,
        onBackground = StarWhite,
        onSurface = StarWhite
    )

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}