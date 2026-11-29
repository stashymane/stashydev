package ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver

val ColorScheme.outlineLow: Color
    get() = onSurface.copy(alpha = 0.1f).compositeOver(background)
