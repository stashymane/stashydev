package ui

import androidx.compose.runtime.Composable
import dev.stashy.home.Inter_VariableFont_opsz_wght
import dev.stashy.home.PlayfairDisplay_VariableFont_wght
import dev.stashy.home.Res
import org.jetbrains.compose.resources.preloadFont

@Composable
actual fun PreloadPlatformContent() {
    val _ = preloadFont(Res.font.Inter_VariableFont_opsz_wght)
    val _ = preloadFont(Res.font.PlayfairDisplay_VariableFont_wght)
}
