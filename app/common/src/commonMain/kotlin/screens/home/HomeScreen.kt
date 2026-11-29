package screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import dev.stashy.navigation.compose.LocalNavigator
import dev.stashy.standard.ui.components.scroll.VerticalScrollbar
import dev.stashy.standard.ui.responsive.ContainerSize
import dev.stashy.standard.ui.responsive.LocalResponsiveInfo
import model.Links
import model.getIcon
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import screens.home.components.SiteFooter
import ui.LocalScaffoldPadding
import ui.components.nav.NavBlock
import ui.components.nav.SocialIcon
import ui.preview.DevicePreview
import ui.preview.PreviewHost

@Composable
fun HomeScreen(
    vm: HomeScreenViewmodel = koinInject()
) {
    val navigator = LocalNavigator.current
    val scrollState = rememberScrollState()

    val expanded = LocalResponsiveInfo.current.width > ContainerSize.Medium

    Row {
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(LocalScaffoldPadding.current)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        ) {
            Grid(
                {
                    if (expanded) {
                        column(1f / 2f)
                        column(1f / 2f)
                    } else {
                        column(1.fr)
                    }

                    gap(16.dp)
                },
                Modifier.fillMaxWidth()
            ) {
                Text(
                    "stashymane",
                    Modifier.padding(vertical = 8.dp, horizontal = 16.dp)
                        .gridItem(alignment = BottomStart),
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = W900,
                        letterSpacing = 0.075.em
                    ),
                )

                Row(
                    Modifier.gridItem().fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                ) {
                    Links.Groups.All.forEach { group ->
                        HeaderLinkSection {
                            group.links.forEach { link ->
                                SocialIcon(
                                    url = link.url,
                                    icon = link.url.getIcon(),
                                    tooltip = link.name
                                )
                            }
                        }
                    }
                }
            }

            Grid(
                {
                    if (expanded) {
                        column(1f / 3f)
                        column(1f / 3f)
                        column(1f / 3f)
                    } else {
                        column(1.fr)
                    }

                    gap(16.dp)
                },
                Modifier.fillMaxWidth()
            ) {
                vm.cards.forEach { card ->
                    NavBlock(
                        Modifier.fillMaxWidth(),
                        onClick = { navigator.navigate(card.screen) },
                        icon = card.icon,
                        text = stringResource(card.title),
                        background = { card.background.invoke(this) })
                }
            }

            SiteFooter()
        }
        VerticalScrollbar(scrollState)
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
