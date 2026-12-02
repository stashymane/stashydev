package screens.projects.components

import Project
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.stashy.standard.ui.components.InlineIcon
import dev.stashy.standard.ui.components.toRelativeString
import dev.stashy.standard.ui.gradients.fullRadialGradient
import dev.stashy.standard.ui.gradients.stop
import dev.stashy.standard.ui.gradients.toEasingFunction
import icons.Icons
import icons.outline.Briefcases
import model.composeColor
import ui.components.Badge
import ui.components.LanguageBadge
import ui.components.LinkButton
import ui.modifiers.outerBorder
import ui.preview.ComponentPreview
import ui.preview.PreviewData
import ui.preview.PreviewHost
import ui.theme.AppTheme
import ui.theme.outlineLow

@Composable
fun ProjectCard(
    project: Project,
    modifier: Modifier = Modifier,
) {
    val containerColor = MaterialTheme.colorScheme.surface
    val languageColor = project.languages.firstOrNull()?.composeColor
        ?: MaterialTheme.colorScheme.primary
    val outlineColor = MaterialTheme.colorScheme.outlineLow

    AppTheme(languageColor, animate = false) {
        val innerContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            .compositeOver(containerColor)

        Column(
            modifier.outerBorder(1.dp, outlineColor)
                .drawWithCache {
                    val gradient = Brush.fullRadialGradient(
                        size = size,
                        x = 0.5f,
                        y = 1f,
                        steps = 6,
                    ) {
                        easing = EaseInOutSine.toEasingFunction()
                        stop(innerContainerColor)
                        stop(containerColor)
                    }

                    onDrawBehind {
                        drawRect(gradient)
                    }
                }.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row {
                Text(
                    project.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            project.updatedAt?.let { updatedAt ->
                ProvideTextStyle(MaterialTheme.typography.labelMedium) {
                    Row {
                        Text("Updated ")
                        Text(updatedAt.toRelativeString())
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                project.languages.forEach { language ->
                    LanguageBadge(language)
                }
            }

            project.description?.let { description ->
                Row {
                    Text(
                        description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = LocalContentColor.current.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(Modifier.heightIn(min = 32.dp).weight(1f))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                project.license?.let { license ->
                    Badge(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ) {
                        InlineIcon(Icons.Outline.Briefcases, contentDescription = null)
                        Text(license)
                    }
                }

                ProvideTextStyle(MaterialTheme.typography.bodyMedium) {
                    if (project.urls.isNotEmpty()) {
                        project.urls.forEach { url ->
                            LinkButton(url, Modifier.padding(horizontal = 6.dp))
                        }
                    }
                }
            }
        }
    }
}

@ComponentPreview
@Composable
private fun ProjectCardPreview() = PreviewHost {
    ProjectCard(PreviewData.project, Modifier.height(IntrinsicSize.Min))
}
