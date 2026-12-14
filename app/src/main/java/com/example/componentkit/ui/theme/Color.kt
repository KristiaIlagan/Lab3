
package com.example.componentkit.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

// Light Blue Theme
private val primaryLight = Color(0xFF2563EB)
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFDBEAFE)
private val onPrimaryContainerLight = Color(0xFF172554)

private val secondaryContainerLight = Color(0xFFE0F2FE)
private val tertiaryContainerLight = Color(0xFFBFDBFE)

// Dark Blue Theme
private val primaryDark = Color(0xFF93C5FD)
private val onPrimaryDark = Color(0xFF082F6B)
private val primaryContainerDark = Color(0xFF1E40AF)
private val onPrimaryContainerDark = Color(0xFFDBEAFE)

private val secondaryContainerDark = Color(0xFF164E63)
private val tertiaryContainerDark = Color(0xFF1E3A8A)

val LightColors = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondaryContainer = secondaryContainerLight,
    tertiaryContainer = tertiaryContainerLight
)

val DarkColors = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondaryContainer = secondaryContainerDark,
    tertiaryContainer = tertiaryContainerDark
)
