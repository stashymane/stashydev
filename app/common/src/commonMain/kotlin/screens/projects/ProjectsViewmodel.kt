package screens.projects

import Project
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.ProjectsRepository
import dev.stashy.data.DataSourceState
import dev.stashy.data.source.map
import featuredProjects
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import latestProjects

data class ProjectsContent(
    val featured: List<Project>,
    val latest: List<Project>,
)

class ProjectsViewmodel(
    repo: ProjectsRepository,
) : ViewModel() {
    private val projects = repo.repos.map { meta ->
        ProjectsContent(
            featured = meta.featuredProjects(),
            latest = meta.latestProjects(),
        )
    }

    val state: StateFlow<DataSourceState<ProjectsContent>> = projects.state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            projects.currentState,
        )

    fun onReload() {
        viewModelScope.launch { projects.refresh() }
    }
}
