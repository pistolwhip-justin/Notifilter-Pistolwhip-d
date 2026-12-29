package co.adityarajput.notifilter.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import co.adityarajput.notifilter.data.models.Filter
import kotlinx.coroutines.flow.Flow

@Dao
interface FilterDao {
    @Upsert
    suspend fun upsert(vararg filters: Filter)

    @Query("SELECT * from filters ORDER BY priority, id")
    fun list(): Flow<List<Filter>>

    @Query("UPDATE filters SET hits = hits + 1 WHERE id = :id")
    suspend fun registerHit(id: Int)

    @Query("UPDATE filters SET historyEnabled = 1 - historyEnabled, hits = 0 WHERE id = :id")
    suspend fun toggleHistory(id: Int)

    @Query("UPDATE filters SET enabled = 1 - enabled WHERE id = :id")
    suspend fun toggleEnabled(id: Int)

    @Delete
    suspend fun delete(filter: Filter)

    @Query("DELETE FROM filters")
    suspend fun deleteAll()

    @Query("""
        SELECT COUNT(*) FROM filters WHERE
            (app_packageName = 'com.google.android.deskclock' AND regexPattern = 'Upcoming alarm') OR
            (app_packageName = 'com.google.android.gm' AND regexPattern IN ('Verify your identity', '[Nn]ewsletter')) OR
            (app_packageName = 'com.wssyncmldm' AND regexPattern = 'software update') OR
            (app_packageName = 'com.whatsapp' AND regexPattern IN ('Book Club', 'Photo')) OR
            (app_packageName = 'com.tumblr' AND regexPattern = 'poll') OR
            (app_packageName = 'org.fdroid' AND regexPattern = 'Update available') OR
            (app_packageName = '.*' AND regexPattern = 'urgent') OR
            (app_packageName = 'tv.twitch.android.app' AND regexPattern = 'live') OR
            (app_packageName = 'com.github.android' AND regexPattern = 'titleMatches("approved your pull request")') OR
            (app_packageName = 'co.adityarajput.mincal' AND regexPattern = '.+')
    """)
    suspend fun countDemoFilters(): Int

    @Query("""
        DELETE FROM filters WHERE
            (app_packageName = 'com.google.android.deskclock' AND regexPattern = 'Upcoming alarm') OR
            (app_packageName = 'com.google.android.gm' AND regexPattern IN ('Verify your identity', '[Nn]ewsletter')) OR
            (app_packageName = 'com.wssyncmldm' AND regexPattern = 'software update') OR
            (app_packageName = 'com.whatsapp' AND regexPattern IN ('Book Club', 'Photo')) OR
            (app_packageName = 'com.tumblr' AND regexPattern = 'poll') OR
            (app_packageName = 'org.fdroid' AND regexPattern = 'Update available') OR
            (app_packageName = '.*' AND regexPattern = 'urgent') OR
            (app_packageName = 'tv.twitch.android.app' AND regexPattern = 'live') OR
            (app_packageName = 'com.github.android' AND regexPattern = 'titleMatches("approved your pull request")') OR
            (app_packageName = 'co.adityarajput.mincal' AND regexPattern = '.+')
    """)
    suspend fun deleteDemoFilters(): Int

    @Transaction
    suspend fun replaceAll(filters: List<Filter>) {
        deleteAll()
        if (filters.isNotEmpty()) upsert(*filters.toTypedArray())
    }
}
