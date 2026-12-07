import data.AboutRepository
import data.ProjectsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.qualifier.named
import org.koin.dsl.module
import screens.about.AboutViewmodel
import screens.home.HomeScreenViewmodel
import screens.projects.ProjectsViewmodel

private const val REPO_SCOPE = "repo-scope"

val KoinModule = module {
    single(named(REPO_SCOPE)) { CoroutineScope(SupervisorJob() + Dispatchers.Default) }

    single { ProjectsRepository(scope = get(named(REPO_SCOPE))) }
    single { AboutRepository(scope = get(named(REPO_SCOPE))) }

    viewModelOf(::HomeScreenViewmodel)
    viewModelOf(::ProjectsViewmodel)
    viewModelOf(::AboutViewmodel)
}
