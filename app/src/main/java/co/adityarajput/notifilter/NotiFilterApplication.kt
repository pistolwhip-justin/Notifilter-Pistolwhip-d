package co.adityarajput.notifilter

import android.app.Application
import co.adityarajput.notifilter.data.AppContainer
import co.adityarajput.notifilter.services.Preferences
import co.adityarajput.notifilter.utils.setWidgetPreviews
import co.adityarajput.notifilter.utils.subscribeWidgetsToFlows
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.acra.ACRA
import org.acra.config.dialog
import org.acra.config.mailSender
import org.acra.data.StringFormat
import org.acra.ktx.initAcra

class NotiFilterApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        if (ACRA.isACRASenderServiceProcess())
            return

        initAcra {
            buildConfigClass = BuildConfig::class.java
            reportFormat = StringFormat.JSON

            mailSender {
                mailTo = Constants.CRASH_REPORT_EMAIL
                subject = "NotiFilter Crash Report"
                additionalSharedPreferences = listOf(Preferences.STATE, Preferences.SETTINGS)
            }

            dialog {
                title = "App Crashed"
                text =
                    "NotiFilter has encountered an unexpected error and crashed. Please report this incident to the developers using the following form."
                commentPrompt = "Your comments:"
                positiveButtonText = "Send email"
            }
        }

        Preferences.init(this)

        container = AppContainer(this)

        if (BuildConfig.DEBUG) {
            // Remove the old built-in demo dataset once from existing test installations.
            val migrationPrefs = getSharedPreferences("notifilter_migrations", MODE_PRIVATE)
            if (!migrationPrefs.getBoolean("demo_filters_removed_4_16_2", false)) {
                runBlocking(Dispatchers.IO) { container.removeDemoFiltersIfPresent() }
                migrationPrefs.edit().putBoolean("demo_filters_removed_4_16_2", true).apply()
            }
        }

        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            this@NotiFilterApplication.setWidgetPreviews()
            subscribeWidgetsToFlows(this@NotiFilterApplication)
        }
    }
}
