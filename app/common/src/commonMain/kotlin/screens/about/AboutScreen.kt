package screens.about

import UserMeta
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.stashy.standard.ui.components.toRelativeString
import dev.stashy.standard.ui.gradients.fullRadialGradient
import dev.stashy.standard.ui.gradients.stop
import dev.stashy.standard.ui.responsive.ContainerSize
import dev.stashy.standard.ui.responsive.LocalResponsiveInfo
import model.Links
import org.koin.compose.viewmodel.koinViewModel
import screens.LoadingFailedScreen
import screens.LoadingScreen
import screens.ScreenContent
import screens.about.components.BusinessCard
import screens.about.components.ContributionGraph
import ui.components.LinkButton
import ui.modifiers.outerBorder
import ui.preview.DevicePreview
import ui.preview.PreviewData
import ui.preview.PreviewHost
import ui.theme.AppSeedColor
import ui.theme.outlineLower
import kotlin.math.min

@Composable
fun AboutScreen(
    vm: AboutViewmodel = koinViewModel()
) {
    val state by vm.state.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        vm.onLaunch()
    }

    AnimatedContent(
        state,
        transitionSpec = { fadeIn() togetherWith fadeOut() }
    ) { screenState ->
        when (screenState) {
            is AboutScreenState.Loading -> LoadingScreen {}
            is AboutScreenState.Failed -> LoadingFailedScreen(onRetry = vm::onReload, error = screenState.error) {
                Text("An error occurred while loading the profile.")
            }

            is AboutScreenState.Success -> AboutScreenContent(screenState.meta)
        }
    }
}

@Composable
private fun AboutScreenContent(meta: UserMeta) = ScreenContent {
    val responsiveInfo = LocalResponsiveInfo.current
    val columns = when {
        responsiveInfo >= ContainerSize.Large -> 3
        else -> 1
    }

    Box(Modifier.outerBorder(1.dp, MaterialTheme.colorScheme.outlineLower)) {
        val surfaceColor = lerp(
            AppSeedColor,
            MaterialTheme.colorScheme.surface, 0.9f
        )

        ContributionGraph(
            graph = meta.contributionGraph,
            peakColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            modifier = Modifier.matchParentSize().padding(4.dp),
            gapFraction = 0.05f
        )

        Grid(
            {
                gap(16.dp)

                repeat(columns) {
                    column(1f / columns)
                }
            },
            Modifier.fillMaxWidth().drawWithCache {
                val gradient = Brush.fullRadialGradient(
                    size = size,
                    scale = 1f,
                    x = 0f,
                    y = 0f,
                ) {
                    stop(surfaceColor)
                    stop(Color.Transparent)
                }
                onDrawWithContent {
                    drawRect(gradient)
                    drawContent()
                }
            }.padding(8.dp)
        ) {
            BusinessCard(meta = meta, Modifier.gridItem(columnSpan = min(columns, 2)))

            Column(
                Modifier.gridItem(alignment = if (columns <= 1) Center else CenterEnd)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = if (columns <= 1) Alignment.CenterHorizontally else Alignment.End
            ) {
                Links.Groups.All.forEach { group ->
                    Column(
                        Modifier.background(MaterialTheme.colorScheme.surfaceContainer)
                            .padding(8.dp)
                    ) {
                        Text(group.name, style = MaterialTheme.typography.labelMedium)

                        group.links.forEach { link ->
                            LinkButton(link.url, Modifier.padding(horizontal = 4.dp))
                        }
                    }
                }
            }
        }
    }

    Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(
            "Data generated from GitHub ${meta.generatedAt.toRelativeString()}",
            style = MaterialTheme.typography.labelMedium,
            color = LocalContentColor.current.copy(alpha = 0.5f)
        )
    }
}

@DevicePreview
@Composable
private fun AboutScreenPreview() = PreviewHost {
    AboutScreenContent(PreviewData.userMeta)
}
