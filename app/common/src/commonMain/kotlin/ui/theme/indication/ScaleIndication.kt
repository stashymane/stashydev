package ui.theme.indication

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.VectorConverter
import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.node.*
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

private data class ScaleIndicationNode(
    private val interactionSource: InteractionSource,
    private val hoveredScale: Float,
    private val pressedScale: Float,
    private val pivot: Boolean,
    private val animationSpec: FiniteAnimationSpec<Float>?
) : Modifier.Node(), DrawModifierNode, CompositionLocalConsumerModifierNode, MeasuredSizeAwareModifierNode {
    var currentSize: IntSize? = null

    val animatedScalePercent = Animatable(1f)
    val animatedPivotPercent = Animatable(Offset(0.5f, 0.5f), Offset.VectorConverter)

    private suspend fun animateToPressed() =
        animatedScalePercent.animateTo(pressedScale, animationSpec())

    private suspend fun animateToHovered() =
        animatedScalePercent.animateTo(hoveredScale, animationSpec())

    private suspend fun animateToResting() =
        animatedScalePercent.animateTo(1f, animationSpec())

    private suspend fun animatePivotTo(pressPosition: Offset?) {
        if (!pivot) return
        val size = currentSize ?: return
        if (size.width == 0 || size.height == 0) return

        val target = pressPosition?.let { Offset(it.x / size.width, it.y / size.height) }
            ?: Offset(0.5f, 0.5f)
        animatedPivotPercent.animateTo(target, pivotAnimationSpec())
    }

    override fun onAttach() {
        coroutineScope.launch {
            var hovered = false
            var focused = false
            var pressedAt: Offset? = null

            interactionSource.interactions.collectLatest { interaction ->
                when (interaction) {
                    is HoverInteraction.Enter -> hovered = true
                    is HoverInteraction.Exit -> hovered = false
                    is FocusInteraction.Focus -> focused = true
                    is FocusInteraction.Unfocus -> focused = false
                    is PressInteraction.Press -> pressedAt = interaction.pressPosition
                    is PressInteraction.Release, is PressInteraction.Cancel -> pressedAt = null
                }

                coroutineScope {
                    launch { animatePivotTo(pressedAt) }
                    pressedAt?.let { animateToPressed() }
                        ?: if (hovered || focused) animateToHovered()
                        else animateToResting()
                }
            }
        }
    }

    override fun ContentDrawScope.draw() {
        scale(
            scale = animatedScalePercent.value,
            pivot = if (pivot) {
                Offset(
                    animatedPivotPercent.value.x * size.width,
                    animatedPivotPercent.value.y * size.height
                )
            } else center
        ) {
            this@draw.drawContent()
        }
    }

    override fun onRemeasured(size: IntSize) {
        currentSize = size
    }

    private fun animationSpec(): FiniteAnimationSpec<Float> =
        animationSpec ?: defaultAnimationSpec()

    @Suppress("UNCHECKED_CAST")
    private fun pivotAnimationSpec(): FiniteAnimationSpec<Offset> =
        (animationSpec ?: defaultAnimationSpec<Float>()) as FiniteAnimationSpec<Offset>

    private fun <T> defaultAnimationSpec(): FiniteAnimationSpec<T> =
        currentValueOf(MaterialTheme.LocalMaterialTheme).motionScheme.fastSpatialSpec()
}

data class ScaleIndication(
    val hoveredScale: Float = ScaleIndicationDefaults.hoveredScale,
    val pressedScale: Float = ScaleIndicationDefaults.pressedScale,
    val pivot: Boolean = ScaleIndicationDefaults.pivot,
    val animationSpec: FiniteAnimationSpec<Float>? = ScaleIndicationDefaults.animationSpec
) : IndicationNodeFactory {
    companion object {
        val Default: ScaleIndication = ScaleIndication()
    }

    override fun create(interactionSource: InteractionSource): DelegatableNode =
        ScaleIndicationNode(interactionSource, hoveredScale, pressedScale, pivot, animationSpec)
}

@Suppress("ConstPropertyName")
object ScaleIndicationDefaults {
    const val hoveredScale = 1f
    const val pressedScale = 0.95f
    const val pivot: Boolean = false
    val animationSpec: FiniteAnimationSpec<Float>? = null
}

@Composable
fun scale(
    hoveredScale: Float? = null,
    pressedScale: Float? = null,
    pivot: Boolean? = null,
    animationSpec: FiniteAnimationSpec<Float>? = null,
): IndicationNodeFactory {
    return if (hoveredScale == null && pressedScale == null && pivot == null && animationSpec == null) {
        ScaleIndication.Default
    } else {
        remember {
            ScaleIndication(
                hoveredScale ?: ScaleIndicationDefaults.hoveredScale,
                pressedScale ?: ScaleIndicationDefaults.pressedScale,
                pivot ?: ScaleIndicationDefaults.pivot,
                animationSpec ?: ScaleIndicationDefaults.animationSpec
            )
        }
    }
}
