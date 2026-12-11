package com.eightbee.app.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = MD3_Dark_Primary,
    onPrimary = MD3_Dark_OnPrimary,
    primaryContainer = MD3_Dark_PrimaryContainer,
    onPrimaryContainer = MD3_Dark_OnPrimaryContainer,
    secondary = MD3_Dark_Secondary,
    onSecondary = MD3_Dark_OnSecondary,
    secondaryContainer = MD3_Dark_SecondaryContainer,
    onSecondaryContainer = MD3_Dark_OnSecondaryContainer,
    background = MD3_Dark_Surface,
    onBackground = MD3_Dark_OnSurface,
    surface = MD3_Dark_Surface,
    outline = MD3_Dark_Outline,
    onSurface = MD3_Dark_OnSurface,
    surfaceVariant = MD3_Dark_SurfaceVariant,
    onSurfaceVariant = MD3_Dark_OnSurfaceVariant
)

private val LightColorScheme = lightColorScheme(
    primary = MD3_Light_Primary,
    onPrimary = MD3_Light_OnPrimary,
    primaryContainer = MD3_Light_PrimaryContainer,
    onPrimaryContainer = MD3_Light_OnPrimaryContainer,
    secondary = MD3_Light_Secondary,
    onSecondary = MD3_Light_OnSecondary,
    secondaryContainer = MD3_Light_SecondaryContainer,
    onSecondaryContainer = MD3_Light_OnSecondaryContainer,
    background = MD3_Light_Surface,
    onBackground = MD3_Light_OnSurface,
    surface = MD3_Light_Surface,
    outline = MD3_Light_Outline,
    onSurface = MD3_Light_OnSurface,
    surfaceVariant = MD3_Light_SurfaceVariant,
    onSurfaceVariant = MD3_Light_OnSurfaceVariant
)

// Chamfered corners, like chip packages and board edges.
private val FlashShapes = Shapes(
    extraSmall = CutCornerShape(3.dp),
    small = CutCornerShape(5.dp),
    medium = CutCornerShape(8.dp),
    large = CutCornerShape(topStart = 14.dp, bottomEnd = 14.dp),
    extraLarge = CutCornerShape(topStart = 20.dp, bottomEnd = 20.dp)
)

@Composable
fun EightBeeAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Off so the Asavios Flash palette shows instead of the wallpaper colors.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = view.context.findActivity()?.window ?: return@SideEffect
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                @Suppress("DEPRECATION")
                window.statusBarColor = colorScheme.surface.toArgb()
            }
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = FlashShapes,
        content = content
    )
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
