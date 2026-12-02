import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImagePainter
import coil3.compose.LocalPlatformContext
import coil3.compose.rememberAsyncImagePainter
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.serviceLoaderEnabled
import coil3.svg.SvgDecoder
import coil3.util.DebugLogger
import dev.stashy.home.Res
import dev.stashy.standard.ui.components.scroll.LocalScrollbarStyle
import dev.stashy.standard.ui.components.scroll.ScrollbarStyle
import dev.stashy.standard.ui.responsive.LocalResponsiveInfo
import dev.stashy.standard.ui.responsive.rememberResponsiveInfo
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration
import tiled.toTiledBrush
import ui.Navigation
import ui.PreloadContent
import ui.modifiers.dotGridOverlay
import ui.preview.DevicePreview
import ui.theme.AppSeedColor
import ui.theme.AppTheme
import ui.theme.LocalThemePaletteCache
import ui.theme.ThemePaletteCache

@Composable
fun App() {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .crossfade(true)
            .components {
                add(KtorNetworkFetcherFactory())
                add(SvgDecoder.Factory())
            }
            .serviceLoaderEnabled(true)
            .logger(DebugLogger())
            .build()
    }

    KoinApplication(koinConfiguration {
        modules(KoinModule)
    }) {
        val paletteCache = remember { ThemePaletteCache() }
        PreloadContent(paletteCache)

        CompositionLocalProvider(
            LocalThemePaletteCache provides paletteCache,
        ) {
            AppTheme(AppSeedColor) {
                val responsiveInfo = rememberResponsiveInfo()
                val scrollbarStyle = ScrollbarStyle.default(thickness = 4.dp)

                Surface(color = MaterialTheme.colorScheme.background) {
                    CompositionLocalProvider(
                        LocalResponsiveInfo provides responsiveInfo,
                        LocalScrollbarStyle provides scrollbarStyle,
                    ) {
                        Box {
                            BackgroundImageOverlay(
                                "drawable/brick_wall_006_diff_2k.webp",
                                Modifier.matchParentSize().graphicsLayer {
                                    blendMode = BlendMode.Multiply
                                },
                                1f
                            )
                            Box(Modifier.matchParentSize().dotGridOverlay(MaterialTheme.colorScheme.background))
                            Navigation()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BackgroundImageOverlay(
    uri: String,
    modifier: Modifier = Modifier,
    alpha: Float = 1f
) {
    val context = LocalPlatformContext.current
    val backgroundPainter = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .data(Res.getUri(uri))
            .crossfade(false)
            .build()
    )
    val backgroundState by backgroundPainter.state.collectAsState()
    val backgroundBrush = remember(backgroundState) {
        val success = backgroundState as? AsyncImagePainter.State.Success
            ?: return@remember SolidColor(Color.Transparent)
        success.result.image.toTiledBrush()
    }

    AnimatedContent(
        backgroundBrush,
        modifier,
        { fadeIn(tween(1000)) togetherWith fadeOut(tween(1000)) }
    ) { backgroundBrush ->
        Box(Modifier.fillMaxSize().background(backgroundBrush, alpha = alpha))
    }
}

@DevicePreview
@Composable
private fun AppPreview() {
    App()
}
