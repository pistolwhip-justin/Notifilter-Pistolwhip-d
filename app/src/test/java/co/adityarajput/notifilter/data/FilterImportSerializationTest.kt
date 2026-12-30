package co.adityarajput.notifilter.data

import co.adityarajput.notifilter.data.models.Action
import co.adityarajput.notifilter.data.models.Filter
import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class FilterImportSerializationTest {
    @Test
    fun currentExportCanBeImported() {
        val exported = listOf(Filter(co.adityarajput.notifilter.data.models.Any, "important", Action.DISMISS))
        val json = Json.encodeToString(exported)

        assertEquals(exported, FilterImport.decode(json))
    }

    @Test
    fun waitBeforeActionDurationRoundTripsInCurrentExport() {
        val filter = Filter(
            co.adityarajput.notifilter.data.models.Any,
            "important",
            Action.DISMISS,
            actionDelayMs = 90_061L,
        )
        val decoded = FilterImport.decode(Json.encodeToString(listOf(filter)))

        assertEquals(90_061L, decoded.single().actionDelayMs)
    }

    @Test
    fun legacyExportWithoutWaitDurationDefaultsToDisabled() {
        val json = """
            [{
              "app": {"name": "Mail", "packageName": "com.example.mail"},
              "regexPattern": "important",
              "action": {"type": "co.adityarajput.notifilter.data.models.Action.DISMISS"},
              "regexTarget": "OR"
            }]
        """.trimIndent()

        assertNull(FilterImport.decode(json).single().actionDelayMs)
    }

    @Test
    fun originalExportWithFloatingPointActionValuesCanBeImported() {
        val json = """
            [
              {
                "app": {"name": "Mail", "packageName": "com.example.mail"},
                "regexPattern": "important",
                "action": {"type": "co.adityarajput.notifilter.data.models.Action.BATCH", "batchLength": 3.0},
                "regexTarget": "OR"
              },
              {
                "app": {"name": "Mail", "packageName": "com.example.mail"},
                "regexPattern": "alert",
                "action": {"type": "co.adityarajput.notifilter.data.models.Action.ALERT", "alertLifespan": 2.0},
                "regexTarget": "TITLE"
              },
              {
                "app": {"name": "Mail", "packageName": "com.example.mail"},
                "regexPattern": "delay",
                "action": {"type": "co.adityarajput.notifilter.data.models.Action.DELAY", "delayLength": 1.5},
                "regexTarget": "CONTENT"
              }
            ]
        """.trimIndent()

        val imported = FilterImport.decode(json)

        assertEquals(Action.BATCH(3), imported[0].action)
        assertEquals(Action.ALERT, imported[1].action)
        assertEquals(Action.DELAY(2), imported[2].action)
    }

    @Test
    fun malformedJsonIsRejectedBeforeReplacement() {
        assertFailsWith<SerializationException> {
            FilterImport.decode("{")
        }
    }

    @Test
    fun nonArrayJsonIsRejected() {
        assertFailsWith<SerializationException> {
            FilterImport.decode("""{"filters": []}""")
        }
    }
}
