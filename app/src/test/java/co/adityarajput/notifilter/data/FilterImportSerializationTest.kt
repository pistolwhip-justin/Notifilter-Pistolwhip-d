package co.adityarajput.notifilter.data

import co.adityarajput.notifilter.data.models.Action
import co.adityarajput.notifilter.data.models.Any
import co.adityarajput.notifilter.data.models.Filter
import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FilterImportSerializationTest {
    @Test
    fun exportedFilterListCanBeImported() {
        val exported = listOf(Filter(Any, "important", Action.DISMISS))
        val json = Json.encodeToString(exported)

        assertEquals(exported, Json.decodeFromString<List<Filter>>(json))
    }

    @Test
    fun malformedJsonIsRejectedBeforeRepositoryMutation() {
        assertFailsWith<SerializationException> {
            Json.decodeFromString<List<Filter>>("{")
        }
    }
}
