package screens.projects

import Project
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight.Companion.Black
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import data.ProjectsRepository
import dev.stashy.data.DataSource
import dev.stashy.data.shared
import dev.stashy.standard.ui.responsive.LocalResponsiveInfo
import org.koin.compose.viewmodel.koinViewModel
import screens.LoadingFailedScreen
import screens.LoadingScreen
import screens.ScreenContent
import screens.home.components.SiteFooter
import screens.projects.components.MoreProjectsButton
import screens.projects.components.ProjectCard
import ui.preview.DevicePreview
import ui.preview.PreviewData
import ui.preview.PreviewHost


@Composable
fun ProjectsScreen(
    vm: ProjectsViewmodel = koinViewModel()
) {
    val state by vm.state.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        vm.onLaunch()
    }

    AnimatedContent(
        state,
        transitionSpec = { fadeIn() togetherWith fadeOut() }
    ) { state ->
        when (state) {
            is Loading -> LoadingScreen {}
            is Failed -> LoadingFailedScreen(onRetry = vm::onReload, error = state.error) {
                Text("An error occurred while loading projects.")
            }

            is Success -> ProjectScreenContent(featured = state.featured, latest = state.latest)
        }
    }
}

@Composable
private fun ProjectScreenContent(
    featured: List<Project>,
    latest: List<Project>,
) = ScreenContent {
    val responsiveInfo = LocalResponsiveInfo.current
    val columns = when {
        responsiveInfo.width >= Large -> 3
        responsiveInfo.width >= Small -> 2
        else -> 1
    }

    Grid(
        {
            repeat(columns) {
                column(1 / columns.toFloat())
            }
            gap(1.dp)
        }
    ) {
        Row(Modifier.gridItem(columnSpan = columns).padding(24.dp, 16.dp)) {
            Text("Featured", style = MaterialTheme.typography.headlineLarge, fontWeight = Black)
        }

        featured.forEach {
            ProjectCard(it, Modifier.fillMaxSize())
        }

        Row(Modifier.gridItem(columnSpan = columns).padding(24.dp, 16.dp)) {
            Text("Latest", style = MaterialTheme.typography.headlineLarge, fontWeight = Black)
        }

        latest.forEach {
            ProjectCard(it, Modifier.fillMaxSize())
        }

        MoreProjectsButton(
            Modifier
                .gridItem(columnSpan = columns - latest.size % columns)
                .fillMaxSize()
        )
    }

    SiteFooter(Modifier.padding(vertical = 16.dp))
}

@DevicePreview
@Composable
private fun ProjectScreenPreview() = PreviewHost {
    val vm = remember {
        ProjectsViewmodel(
            ProjectsRepository(repos = DataSource { PreviewData.repoMeta }.shared())
        )
    }

    LaunchedEffect(Unit) {
        vm.onLaunch()
    }

    ProjectsScreen(vm)
}
