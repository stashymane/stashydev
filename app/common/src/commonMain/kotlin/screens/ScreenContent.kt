package screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.stashy.standard.ui.components.scroll.VerticalScrollbar
import ui.LocalScaffoldPadding

@Composable
fun ScreenContent(
    modifier: Modifier = Modifier.fillMaxSize(),
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit
) {
    val scrollState = rememberScrollState()

    Row(modifier) {
        Column(
            Modifier
                .weight(1f)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(LocalScaffoldPadding.current),
            verticalArrangement,
            horizontalAlignment
        ) {
            content()
        }

        VerticalScrollbar(
            scrollState,
            Modifier.padding(LocalScaffoldPadding.current)
        )
    }
}
