package screens.projects.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration.Companion.Underline
import androidx.compose.ui.unit.dp
import icons.Icons
import icons.outline.ArrowOutwardThick
import ui.modifiers.outerBorder
import ui.preview.ComponentPreview
import ui.preview.PreviewHost
import ui.theme.outlineLow

@Composable
fun MoreProjectsButton(
    modifier: Modifier = Modifier
) {
    val uriHandler = LocalUriHandler.current

    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()

    Surface(
        modifier.outerBorder(1.dp, MaterialTheme.colorScheme.outlineLow)
            .clickable(interactionSource = interactionSource) { uriHandler.openUri("https://github.com/stashymane") }
            .pointerHoverIcon(PointerIcon.Hand),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Box(Modifier.padding(16.dp).heightIn(min = 200.dp)) {
            Column(
                Modifier.align(Alignment.BottomStart),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "More?",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )

                Column {
                    Text("More projects are available on GitHub.")
                    Text("github.com/stashymane", textDecoration = Underline)
                }
            }

            val iconSize by animateDpAsState(if (hovered) 64.dp else 52.dp)

            Icon(
                Icons.Outline.ArrowOutwardThick,
                null,
                Modifier.align(Alignment.TopEnd).alpha(0.5f).size(iconSize)
            )
        }
    }
}

@ComponentPreview
@Composable
private fun MoreProjectsButtonPreview() = PreviewHost {
    MoreProjectsButton()
}
