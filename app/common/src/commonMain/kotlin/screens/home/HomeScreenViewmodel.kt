package screens.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import compose.glorp
import compose.meshGradient
import compose.pixelGrid
import dev.stashy.home.Res
import dev.stashy.home.nav_about
import dev.stashy.home.nav_media
import dev.stashy.home.nav_projects
import icons.Icons
import icons.outlinelarge.Cases
import icons.outlinelarge.FitScreen
import icons.outlinelarge.UserSearch
import model.Screen
import org.jetbrains.compose.resources.StringResource
import ui.theme.AppSeedColor

class HomeScreenViewmodel : ViewModel() {
    val cards: List<HomeScreenCard> = listOf(
        HomeScreenCard(
            Res.string.nav_projects,
            Screen.Projects,
            Icons.OutlineLarge.Cases,
            {
                Box(Modifier.matchParentSize().pixelGrid {
                    bgColor = MaterialTheme.colorScheme.background
                    color1 = MaterialTheme.colorScheme.surface
                    color2 = MaterialTheme.colorScheme.surfaceContainer
                    color3 = AppSeedColor
                    color4 = MaterialTheme.colorScheme.onSurface

                    scale = 0.6f
                    bloomRadius = 60f
                    bloomIntensity = 0.025f
                    bloomThreshold = 0.3f
                    randomAmount = 0.15f
                })
            }
        ),
        HomeScreenCard(
            Res.string.nav_media,
            Screen.Media,
            Icons.OutlineLarge.FitScreen,
            {
                Box(Modifier.matchParentSize().meshGradient {
                    color1 = AppSeedColor
                    color2 = MaterialTheme.colorScheme.primary
                    color3 = MaterialTheme.colorScheme.surface
                    color4 = MaterialTheme.colorScheme.background

                    speed = 0.7f
                    warp = 1f
                })
            }
        ),
        HomeScreenCard(
            Res.string.nav_about,
            Screen.About,
            Icons.OutlineLarge.UserSearch,
            { Box(Modifier.matchParentSize().glorp()) }
        )
    )
}

data class HomeScreenCard(
    val title: StringResource,
    val screen: Screen,
    val icon: ImageVector,
    val background: @Composable BoxScope.() -> Unit
)
