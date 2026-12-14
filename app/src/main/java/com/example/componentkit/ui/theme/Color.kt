
package com.example.componentkit.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

// Light Theme Colors
private val primaryLight = Color(0xFF405D92)
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFD8E2FF)
private val onPrimaryContainerLight = Color(0xFF001A42)

private val secondaryContainerLight = Color(0xFFDCE2F9)
private val tertiaryContainerLight = Color(0xFFFFDCC2)

// Dark Theme Colors
private val primaryDark = Color(0xFFADC6FF)
private val onPrimaryDark = Color(0xFF092F60)
private val primaryContainerDark = Color(0xFF284777)
private val onPrimaryContainerDark = Color(0xFFD8E2FF)

private val secondaryContainerDark = Color(0xFF41475A)
private val tertiaryContainerDark = Color(0xFF5A4130)

// Light Color Scheme
val LightColors = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondaryContainer = secondaryContainerLight,
    tertiaryContainer = tertiaryContainerLight
)

// Dark Color Scheme
val DarkColors = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondaryContainer = secondaryContainerDark,
    tertiaryContainer = tertiaryContainerDark
)
