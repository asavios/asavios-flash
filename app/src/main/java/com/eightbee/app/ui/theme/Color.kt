package com.eightbee.app.ui.theme

import androidx.compose.ui.graphics.Color

// Asavios Flash palette: a circuit board under the bench lamp.
// Solder-mask green surfaces, copper-trace accents, silkscreen-white text.

// Dark (default): solder mask + copper
val MD3_Dark_Primary = Color(0xFFE8A25C)            // copper trace
val MD3_Dark_OnPrimary = Color(0xFF3A1F05)
val MD3_Dark_PrimaryContainer = Color(0xFF6B3F14)
val MD3_Dark_OnPrimaryContainer = Color(0xFFFFDDB8)

val MD3_Dark_Secondary = Color(0xFFC4CCC8)          // tin / solder
val MD3_Dark_OnSecondary = Color(0xFF1E2A25)
val MD3_Dark_SecondaryContainer = Color(0xFF2C4A40)
val MD3_Dark_OnSecondaryContainer = Color(0xFFDCE8E2)

val MD3_Dark_Surface = Color(0xFF0C2A22)            // solder mask
val MD3_Dark_OnSurface = Color(0xFFEEF2E6)          // silkscreen
val MD3_Dark_SurfaceVariant = Color(0xFF1A4236)
val MD3_Dark_OnSurfaceVariant = Color(0xFFA9C2B5)
val MD3_Dark_Outline = Color(0xFF4F7264)

// Light: bare FR4 board + mask green
val MD3_Light_Primary = Color(0xFF0F5A44)
val MD3_Light_OnPrimary = Color(0xFFFFFFFF)
val MD3_Light_PrimaryContainer = Color(0xFFBFE8D3)
val MD3_Light_OnPrimaryContainer = Color(0xFF002118)

val MD3_Light_Secondary = Color(0xFF8A4E17)         // copper
val MD3_Light_OnSecondary = Color(0xFFFFFFFF)
val MD3_Light_SecondaryContainer = Color(0xFFFFDCBD)
val MD3_Light_OnSecondaryContainer = Color(0xFF2E1500)

val MD3_Light_Surface = Color(0xFFF1F0E4)           // FR4
val MD3_Light_OnSurface = Color(0xFF15201B)
val MD3_Light_SurfaceVariant = Color(0xFFDDE3D6)
val MD3_Light_OnSurfaceVariant = Color(0xFF3F4943)
val MD3_Light_Outline = Color(0xFF6F7A72)

// Status & terminal
val SuccessGreen = Color(0xFF3FB86A)
val SuccessGreenLight = Color(0xFFDDF3E4)
val StatusError = Color(0xFFE5484D)
val StatusWarning = Color(0xFFF2B33D)
val StatusInfo = Color(0xFF4AA3C8)
val ActionBlue = Color(0xFF2F7FA6)
val TerminalBackground = Color(0xFF071A15)
val TerminalBorder = Color(0xFF1F3D33)
val TerminalPrompt = Color(0xFF7CE38B)              // status LED
val TerminalTextDefault = Color(0xFF7F9A8E)
val TerminalTextPrompt = Color(0xFFE6EFE8)
