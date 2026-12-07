package screens.about

import UserMeta
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.AboutRepository
import dev.stashy.data.DataSourceState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AboutViewmodel(
    private val repo: AboutRepository,
) : ViewModel() {
    val state: StateFlow<DataSourceState<UserMeta>> = repo.data.state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            repo.data.currentState,
        )

    fun onReload() {
        viewModelScope.launch { repo.data.refresh() }
    }
}
