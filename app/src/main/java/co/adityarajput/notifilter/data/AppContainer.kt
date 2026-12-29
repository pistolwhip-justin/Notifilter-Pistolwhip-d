package co.adityarajput.notifilter.data

import android.content.Context
import co.adityarajput.notifilter.data.models.*
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json

class AppContainer(private val context: Context) {
    val repository: Repository by lazy {
        Repository(
            NotiFilterDatabase.getDatabase(context).filterDao(),
            NotiFilterDatabase.getDatabase(context).notificationDao(),
        )
    }

    suspend fun export() =
        Json.encodeToString<List<Filter>>(repository.filters().first())

    suspend fun import(json: String) {
        // Decode and validate the complete export before touching the current filters.
        val importedFilters = FilterImport.decode(json)
        repository.replaceFilters(importedFilters)
    }

    suspend fun removeDemoFiltersIfPresent() = repository.removeDemoFiltersIfPresent()


}
