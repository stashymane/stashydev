package data

import RepoMeta
import dev.stashy.data.CachePolicy
import dev.stashy.data.DataSource
import dev.stashy.data.cached
import dev.stashy.data.deserialize
import json
import kotlinx.coroutines.CoroutineScope

value class ProjectsRepository(
    val repos: DataSource<RepoMeta>,
) {
    constructor(scope: CoroutineScope) : this(
        repos = DataSource { StaticApi.fetch("repo.json") }
            .deserialize<RepoMeta>(json)
            .cached(scope, CachePolicy.Bounded(1))
    )

    suspend fun preload() {
        repos.await()
    }
}
