package screens

import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.stashy.standard.ui.components.scroll.VerticalScrollbar
import dev.stashy.standard.ui.components.scroll.rememberScrollbarState
import dev.stashy.standard.ui.modifiers.verticalScrollShadow
import ui.LocalScaffoldPadding

@Composable
fun ScreenContent(
    modifier: Modifier = Modifier.fillMaxSize(),
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit
) {
    val scrollState = rememberScrollState()
    val scrollbarState = rememberScrollbarState(scrollState)

    Row(modifier) {
        Column(
            Modifier
                .weight(1f)
                .fillMaxSize()
                .verticalScrollShadow(
                    scrollbarState,
                    height = 128.dp,
                    color = MaterialTheme.colorScheme.surface,
                    easing = EaseOutCubic
                )
                .verticalScroll(scrollState)
                .padding(LocalScaffoldPadding.current),
            verticalArrangement,
            horizontalAlignment
        ) {
            content()
        }

        VerticalScrollbar(
            scrollbarState,
            Modifier.padding(LocalScaffoldPadding.current)
        )
    }
}
