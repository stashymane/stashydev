package model

import androidx.navigation3.runtime.NavKey
import io.ktor.resources.*
import kotlinx.serialization.Serializable

@Serializable
sealed value class Screen : NavKey {
    @Serializable
    sealed class Popup : Screen() {
        //TODO popup screens
    }

    @Serializable
    @Resource("/")
    value object Home : Screen()

    @Serializable
    @Resource("/projects")
    value object Projects : Screen()

    @Serializable
    @Resource("/media")
    value object Media : Screen()

    @Serializable
    @Resource("/about")
    value object About : Screen()
}

val TopLevelRoutes: Set<Screen> = setOf(
    Screen.Home,
    Screen.Projects,
    Screen.Media,
    Screen.About,
)
