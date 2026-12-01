package screens.home

import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.stashy.navigation.compose.LocalNavigator
import dev.stashy.standard.ui.components.scroll.VerticalScrollbar
import dev.stashy.standard.ui.components.scroll.rememberScrollbarState
import dev.stashy.standard.ui.modifiers.verticalScrollShadow
import dev.stashy.standard.ui.responsive.ContainerSize
import dev.stashy.standard.ui.responsive.LocalResponsiveInfo
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import screens.home.components.HomeHeader
import screens.home.components.NavBlock
import ui.LocalScaffoldPadding
import ui.preview.DevicePreview
import ui.preview.PreviewHost
import ui.theme.outlineLow

@Composable
fun HomeScreen(
    vm: HomeScreenViewmodel = koinInject()
) {
    val navigator = LocalNavigator.current
    val scrollState = rememberScrollState()
    val scrollbarState = rememberScrollbarState(scrollState)

    val expanded = LocalResponsiveInfo.current.width > ContainerSize.Medium

    Row {
        Column(
            Modifier
                .weight(1f)
                .verticalScrollShadow(
                    scrollbarState,
                    height = 128.dp,
                    color = MaterialTheme.colorScheme.background,
                    easing = EaseOutCubic
                )
                .verticalScroll(scrollState)
                .padding(LocalScaffoldPadding.current),
        ) {
            HomeHeader(expanded, Modifier.fillMaxWidth().padding(16.dp))

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineLow)

            Grid(
                {
                    if (expanded) {
                        column(1.fr)
                        column(GridTrackSize.Auto)
                        column(1.fr)
                        column(GridTrackSize.Auto)
                        column(1.fr)
                    } else {
                        column(1.fr)
                    }
                },
                Modifier.fillMaxWidth()
            ) {
                vm.cards.forEachIndexed { index, card ->
                    NavBlock(
                        Modifier.fillMaxSize(),
                        onClick = { navigator.navigate(card.screen) },
                        icon = card.icon,
                        text = stringResource(card.title),
                        background = { card.background.invoke(this) })

                    if (index < vm.cards.size)
                        if (expanded) VerticalDivider(color = MaterialTheme.colorScheme.outlineLow)
                        else HorizontalDivider(color = MaterialTheme.colorScheme.outlineLow)
                }
            }
        }
        VerticalScrollbar(scrollbarState)
    }
}

@Composable
fun HeaderLinkSection(content: @Composable () -> Unit) {
    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            Modifier.border(
                BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
            )
        ) {
            content()
        }
    }
}

@Composable
private fun LinkDivider() {
    VerticalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
}


@DevicePreview
@Composable
private fun HomeScreenPreview() = PreviewHost {
    val vm = remember { HomeScreenViewmodel() }
    HomeScreen(vm)
}
