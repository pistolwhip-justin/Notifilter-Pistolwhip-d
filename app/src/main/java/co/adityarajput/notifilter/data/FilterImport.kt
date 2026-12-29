package co.adityarajput.notifilter.data

import co.adityarajput.notifilter.data.models.Filter
import kotlinx.serialization.SerializationException
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlin.math.ceil

/**
 * Reads exports from this fork and the original NotiFilter model.
 *
 * Older exports stored duration values as floating-point numbers and represented ALERT
 * with an alertLifespan property. The current model uses whole-number durations and
 * an ALERT singleton, so normalize only those known schema differences before decoding.
 */
object FilterImport {
    private val parser = Json { ignoreUnknownKeys = true }

    fun decode(source: String): List<Filter> {
        val root = parser.parseToJsonElement(source) as? JsonArray
            ?: throw SerializationException("Filter export must be a JSON array")

        val normalized = JsonArray(root.map { filterElement ->
            val filter = filterElement as? JsonObject
                ?: throw SerializationException("Each filter must be a JSON object")
            val action = filter["action"] as? JsonObject
                ?: throw SerializationException("Filter action is missing or invalid")
            val type = action["type"]?.jsonPrimitive?.content
                ?: throw SerializationException("Filter action type is missing")
            val actionName = type.substringAfterLast('.')

            val normalizedAction = when (actionName) {
                "ALERT" -> buildJsonObject { put("type", JsonPrimitive(type)) }
                "BATCH" -> normalizeDuration(action, "batchLength")
                "DELAY" -> normalizeDuration(action, "delayLength", nullable = true)
                "DEBOUNCE" -> normalizeDuration(action, "cooldownLength")
                "DISTURB" -> normalizeDuration(action, "pauseLength")
                "DISMISS_STALE" -> normalizeDuration(action, "retentionLength")
                else -> action
            }

            JsonObject(filter + ("action" to normalizedAction))
        })

        return parser.decodeFromString<List<Filter>>(normalized.toString())
    }

    private fun normalizeDuration(
        action: JsonObject,
        field: String,
        nullable: Boolean = false,
    ): JsonObject {
        val raw = action[field] ?: return action
        if (nullable && raw.toString() == "null") return action
        val number = raw.jsonPrimitive.content.toDoubleOrNull()
            ?: throw SerializationException("Invalid duration value for $field")
        val wholeMinutesOrUnits = ceil(number).toInt().coerceAtLeast(1)
        return JsonObject(action + (field to JsonPrimitive(wholeMinutesOrUnits)))
    }
}
