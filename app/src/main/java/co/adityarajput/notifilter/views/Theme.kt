package co.adityarajput.notifilter.views

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import co.adityarajput.notifilter.R

enum class Brightness(val icon: Int, val description: Int) {
    LIGHT(R.drawable.light_mode, R.string.light),
    SYSTEM(R.drawable.brightness_medium, R.string.system),
    DARK(R.drawable.dark_mode, R.string.dark),
}

private val Black = Color(0xFF000000)
private val White = Color(0xFFFFFFFF)
private val DividerGrey = Color(0xFF666666)
private val SettingsSurface = Color(0xFF1B1B1D)
private val SecondaryTextGrey = Color(0xFFB3B3B3)

@Composable
fun Theme(brightness: Brightness = Brightness.DARK, content: @Composable () -> Unit) {
    val context = LocalContext.current
    val systemScheme = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        dynamicDarkColorScheme(context)
    } else {
        darkColorScheme()
    }
    val oledScheme = systemScheme.copy(
        background = Black,
        surface = SettingsSurface,
        surfaceVariant = SettingsSurface,
        surfaceTint = Black,
        primaryContainer = Black,
        secondaryContainer = Black,
        tertiaryContainer = Black,
        errorContainer = Black,
        onPrimary = White,
        onSecondary = White,
        onTertiary = White,
        onPrimaryContainer = White,
        onSecondaryContainer = White,
        onTertiaryContainer = White,
        onError = White,
        onErrorContainer = White,
        surfaceContainerLowest = SettingsSurface,
        surfaceContainerLow = SettingsSurface,
        surfaceContainer = SettingsSurface,
        surfaceContainerHigh = SettingsSurface,
        surfaceContainerHighest = SettingsSurface,
        onBackground = White,
        onSurface = White,
        onSurfaceVariant = SecondaryTextGrey,
        outline = DividerGrey,
        outlineVariant = DividerGrey,
    )
    MaterialTheme(
        colorScheme = oledScheme,
        typography = Typography(),
        content = content,
    )
}
