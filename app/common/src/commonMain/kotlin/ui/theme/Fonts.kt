package ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import dev.stashy.home.*
import org.jetbrains.compose.resources.Font

@Composable
fun rememberAppTypography(base: Typography): Typography {
    val interFont = FontFamily(
        Font(
            Res.font.Inter_VariableFont_opsz_wght, W100, Normal,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        ),
        Font(
            Res.font.Inter_Italic_VariableFont_opsz_wght, W100, Italic,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        )
    )

    val playfairFont = FontFamily(
        Font(
            Res.font.PlayfairDisplay_VariableFont_wght, W100, Normal,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        ),
        Font(
            Res.font.PlayfairDisplay_Italic_VariableFont_wght, W100, Italic,
            variationSettings = FontVariation.Settings(FontVariation.weight(400))
        )
    )

    val geologicaFont = FontFamily(
        Font(
            Res.font.`Geologica_VariableFont_CRSV,SHRP,slnt,wght`, W100, Normal,
            variationSettings = FontVariation.Settings(
                FontVariation.weight(400),
                FontVariation.slant(0f),
                FontVariation.Setting("SHRP", 0f)
            )
        )
    )

    return remember(base, interFont, playfairFont, geologicaFont) {
        with(base) {
            copy(
                displayLarge = displayLarge.copy(fontFamily = geologicaFont),
                displayMedium = displayMedium.copy(fontFamily = geologicaFont),
                displaySmall = displaySmall.copy(fontFamily = geologicaFont),
                headlineLarge = headlineLarge.copy(fontFamily = playfairFont),
                headlineMedium = headlineMedium.copy(fontFamily = playfairFont),
                headlineSmall = headlineSmall.copy(fontFamily = playfairFont),
                titleLarge = titleLarge.copy(fontFamily = geologicaFont),
                titleMedium = titleMedium.copy(fontFamily = geologicaFont),
                titleSmall = titleSmall.copy(fontFamily = geologicaFont),
                bodyLarge = bodyLarge.copy(fontFamily = interFont),
                bodyMedium = bodyMedium.copy(fontFamily = interFont),
                bodySmall = bodySmall.copy(fontFamily = interFont),
                labelLarge = labelLarge.copy(fontFamily = interFont),
                labelMedium = labelMedium.copy(fontFamily = interFont),
                labelSmall = labelSmall.copy(fontFamily = interFont),
            )
        }
    }
}
