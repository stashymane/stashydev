package ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.intl.Locale
import dev.stashy.home.Inter_VariableFont_opsz_wght
import dev.stashy.home.PlayfairDisplay_VariableFont_wght
import dev.stashy.home.Res
import dev.stashy.standard.coroutine.runCatchingSuspend
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.preloadFont
import org.jetbrains.compose.resources.readResourceBytes

@Composable
actual fun PreloadPlatformContent() {
    val _ = preloadFont(Res.font.Inter_VariableFont_opsz_wght)
    val _ = preloadFont(Res.font.PlayfairDisplay_VariableFont_wght)

    val language = Locale.current.language
    LaunchedEffect(language) {
        preloadStringResources(language.takeIf { it != "en" })
    }
}

private val stringResourcePackages = listOf(
    "dev.stashy.home",
    "dev.stashy.standard.ui.components",
)

private suspend fun preloadStringResources(language: String? = null) {
    for (pkg in stringResourcePackages) {
        val _ = runCatchingSuspend {
            readStringResource(pkg, language, "commonMain")
        }.getOrThrow()
    }
}

@OptIn(InternalResourceApi::class)
private suspend fun readStringResource(pkg: String, lang: String? = null, sourceSet: String = "commonMain") =
    readResourceBytes(buildString {
        append("composeResources/$pkg/values")
        lang?.let { append("-$it") }
        append("/strings.$sourceSet.cvr")
    })
