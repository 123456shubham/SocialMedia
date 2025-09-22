package org.example.socialmedia.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity

enum class DiagonalPosition { TOP, BOTTOM, LEFT, RIGHT }
enum class DiagonalDirection { LEFT, RIGHT }

/**
 * Shape with diagonal clipping
 */
private class DiagonalShape(
    private val angleDp: Dp,
    private val position: DiagonalPosition,
    private val direction: DiagonalDirection,
    private val density: Density
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val cutPx = with(this.density) { angleDp.toPx() }
        val path = Path()

        when (position) {
            DiagonalPosition.TOP -> {
                if (direction == DiagonalDirection.LEFT) {
                    path.moveTo(0f, cutPx)
                    path.lineTo(size.width, 0f)
                    path.lineTo(size.width, size.height)
                    path.lineTo(0f, size.height)
                } else {
                    path.moveTo(0f, 0f)
                    path.lineTo(size.width, cutPx)
                    path.lineTo(size.width, size.height)
                    path.lineTo(0f, size.height)
                }
            }
            DiagonalPosition.BOTTOM -> {
                if (direction == DiagonalDirection.LEFT) {
                    path.moveTo(0f, 0f)
                    path.lineTo(size.width, 0f)
                    path.lineTo(size.width, size.height - cutPx)
                    path.lineTo(0f, size.height)
                } else {
                    path.moveTo(0f, 0f)
                    path.lineTo(size.width, 0f)
                    path.lineTo(size.width, size.height)
                    path.lineTo(0f, size.height - cutPx)
                }
            }
            DiagonalPosition.LEFT -> {
                if (direction == DiagonalDirection.LEFT) {
                    path.moveTo(cutPx, 0f)
                    path.lineTo(size.width, 0f)
                    path.lineTo(size.width, size.height)
                    path.lineTo(0f, size.height)
                } else {
                    path.moveTo(0f, 0f)
                    path.lineTo(size.width, 0f)
                    path.lineTo(size.width, size.height)
                    path.lineTo(cutPx, size.height)
                }
            }
            DiagonalPosition.RIGHT -> {
                if (direction == DiagonalDirection.LEFT) {
                    path.moveTo(0f, 0f)
                    path.lineTo(size.width - cutPx, 0f)
                    path.lineTo(size.width, size.height)
                    path.lineTo(0f, size.height)
                } else {
                    path.moveTo(0f, 0f)
                    path.lineTo(size.width, 0f)
                    path.lineTo(size.width - cutPx, size.height)
                    path.lineTo(0f, size.height)
                }
            }
        }

        path.close()
        return Outline.Generic(path)
    }
}

/**
 * Composable wrapper for Diagonal clipping
 */
@Composable
fun DiagonalLayout(
    modifier: Modifier = Modifier,
    angle: Dp = 32.dp,
    position: DiagonalPosition = DiagonalPosition.TOP,
    direction: DiagonalDirection = DiagonalDirection.LEFT,
    content: @Composable BoxScope.() -> Unit
) {
    val density = LocalDensity.current
    Box(
        modifier = modifier.clip(DiagonalShape(angle, position, direction, density))
    ) {
        content()
    }
}
