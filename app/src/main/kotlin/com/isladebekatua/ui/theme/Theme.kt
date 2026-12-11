package com.isladebekatua.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


import androidx.compose.material3.*

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.sp

// ---------- LIGHT THEME KOLOREAK ----------

val Blue500 = Color(0xFF2196F3)
val Green500 = Color(0xFF4CAF50)
val Yellow500 = Color(0xFFFFC107)
val Red500 = Color(0xFFF44336)
val LightGray = Color(0xFFF5F5F5)
val DarkGray = Color(0xFF212121)

// Light theme
private val LightColorScheme = lightColorScheme(
    primary = Green500,
    onPrimary = Color.White,
    secondary = Blue500,
    onSecondary = Color.White,
    error = Red500,
    background = LightGray,
    surface = Color.White,
    onBackground = DarkGray,
    onSurface = DarkGray,
    containerColor = berdea
)

// ---------- TIPOGRAFIAK ----------

val GameTypography = Typography(
    titleLarge = androidx.compose.ui.text.TextStyle(fontSize = 24.sp, color = DarkGray),
    titleMedium = androidx.compose.ui.text.TextStyle(fontSize = 20.sp, color = DarkGray),
    bodyMedium = androidx.compose.ui.text.TextStyle(fontSize = 16.sp, color = DarkGray)
)

// ---------- FORMAK ----------

val GameShapes = Shapes(
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(16.dp)
)

// ---------- THEME COMPOSABLE ----------

@Composable
fun GameTheme(
    darkTheme: Boolean = false, // Lehenetsia: argia
    content: @Composable () -> Unit
) {
    val colors = LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = GameTypography,
        shapes = GameShapes,
        content = content
    )
}
