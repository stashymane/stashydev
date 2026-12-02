package ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import com.materialkolor.Contrast
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamicColorScheme
import com.materialkolor.dynamiccolor.ColorSpec

@Immutable
data class ThemePaletteKey(
    val seedColor: Color,
    val isDark: Boolean,
    val style: PaletteStyle = TonalSpot,
    val contrastLevel: Double = Contrast.Default.value,
    val specVersion: ColorSpec.SpecVersion = SPEC_2025,
)

class ThemePaletteCache(
    private val maxRetainedEntries: Int = 20,
) {
    private class Entry(
        val colorScheme: ColorScheme,
        var refCount: Int,
    )

    private val entries = LinkedHashMap<ThemePaletteKey, Entry>()

    fun acquire(key: ThemePaletteKey): ColorScheme {
        val entry = entries.remove(key) ?: Entry(colorScheme = key.toColorScheme(), refCount = 0)
        entry.refCount++
        entries[key] = entry
        return entry.colorScheme
    }

    fun prefill(keys: Iterable<ThemePaletteKey>) {
        keys.forEach { key ->
            val _ = entries.getOrPut(key) { Entry(colorScheme = key.toColorScheme(), refCount = 0) }
        }
        evictUnreferenced()
    }

    fun release(key: ThemePaletteKey) {
        val entry = entries[key] ?: return
        entry.refCount--
        evictUnreferenced()
    }

    private fun evictUnreferenced() {
        var unreferenced = entries.count { it.value.refCount <= 0 }
        if (unreferenced <= maxRetainedEntries) return

        val iterator = entries.iterator()
        while (iterator.hasNext() && unreferenced > maxRetainedEntries) {
            val [_, entry] = iterator.next()
            if (entry.refCount <= 0) {
                iterator.remove()
                unreferenced--
            }
        }
    }

    private fun ThemePaletteKey.toColorScheme() = dynamicColorScheme(
        seedColor = seedColor,
        isDark = isDark,
        style = style,
        contrastLevel = contrastLevel,
        specVersion = specVersion
    )
}

val LocalThemePaletteCache = staticCompositionLocalOf<ThemePaletteCache?> { null }

@Composable
fun rememberSharedColorScheme(
    seedColor: Color,
    isDark: Boolean,
    style: PaletteStyle = TonalSpot,
    contrastLevel: Double = Contrast.Default.value,
    specVersion: ColorSpec.SpecVersion = SPEC_2025,
): ColorScheme {
    val cache = checkNotNull(LocalThemePaletteCache.current) {
        "LocalThemePaletteCache is not provided."
    }
    val key = ThemePaletteKey(seedColor, isDark, style, contrastLevel, specVersion)
    val colorScheme = remember(cache, key) { cache.acquire(key) }

    DisposableEffect(cache, key) {
        onDispose { cache.release(key) }
    }

    return colorScheme
}
