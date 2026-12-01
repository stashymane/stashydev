package ui

import Project
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.materialkolor.PaletteStyle
import data.AboutRepository
import data.ProjectsRepository
import model.composeColor
import model.isDark
import org.koin.compose.koinInject
import ui.theme.ThemePaletteCache
import ui.theme.ThemePaletteKey

@Composable
fun PreloadContent(
    paletteCache: ThemePaletteCache,
    projects: ProjectsRepository = koinInject(),
    about: AboutRepository = koinInject()
) {
    PreloadPlatformContent()

    val isDark = LocalSettings.current.themeMode.isDark()

    LaunchedEffect(isDark) {
        paletteCache.prefill(
            Project.Language.entries
                .mapNotNull { it.composeColor }
                .map { ThemePaletteKey(it, isDark, PaletteStyle.Expressive) }
        )
    }
    LaunchedEffect(projects) {
        projects.preload()
    }
    LaunchedEffect(about) {
        about.preload()
    }
}
