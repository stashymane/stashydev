package data

import UserMeta
import dev.stashy.data.CachePolicy
import dev.stashy.data.DataSource
import dev.stashy.data.cached
import dev.stashy.data.deserialize
import json
import kotlinx.coroutines.CoroutineScope

value class AboutRepository(
    val data: DataSource<UserMeta>,
) {
    constructor(scope: CoroutineScope) : this(
        data = DataSource { StaticApi.fetch("user.json") }
            .deserialize<UserMeta>(json)
            .cached(scope, CachePolicy.Bounded(1))
    )

    suspend fun preload() {
        data.await()
    }
}
