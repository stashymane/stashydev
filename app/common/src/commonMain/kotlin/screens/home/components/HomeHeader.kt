package screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import model.Links
import model.getIcon
import screens.home.HeaderLinkSection
import ui.components.nav.SocialIcon
import ui.preview.ComponentPreview
import ui.preview.PreviewHost
import withTrim

@Composable
fun HomeHeader(
    expanded: Boolean,
    modifier: Modifier = Modifier,
) {
    Grid(
        {
            if (expanded) {
                column(1.fr)
                column(GridTrackSize.Auto)
            } else {
                column(1f)
            }
        },
        modifier
    ) {
        Text(
            "stashymane",
            Modifier.padding(vertical = 8.dp, horizontal = 16.dp)
                .gridItem(alignment = CenterStart),
            style = MaterialTheme.typography.displaySmall.withTrim(),
            maxLines = 1
        )

        Row(
            Modifier.gridItem(alignment = Alignment.CenterEnd).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
        ) {
            Links.Groups.All.forEach { group ->
                HeaderLinkSection {
                    group.links.forEach { link ->
                        SocialIcon(
                            url = link.url,
                            icon = link.url.getIcon(),
                            tooltip = link.name
                        )
                    }
                }
            }
        }
    }
}

@ComponentPreview
@Composable
private fun HomeHeaderPreview() = PreviewHost {
    Column(verticalArrangement = Arrangement.spacedBy(32.dp)) {
        HomeHeader(true)
    }
}

@ComponentPreview
@Composable
private fun HomeHeaderCollapsedPreview() = PreviewHost {
    Column(verticalArrangement = Arrangement.spacedBy(32.dp)) {
        HomeHeader(false)
    }
}
