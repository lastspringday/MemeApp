package com.training.memeapp.editor.presentation.components

import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import com.training.memeapp.editor.presentation.MemeText
import com.training.memeapp.editor.presentation.TextBoxInteractionState
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun DraggableContainer(
    modifier: Modifier = Modifier,
    children: List<MemeText>,
    textBoxInteractionState: TextBoxInteractionState,
    onChildTransformChanged: (textMemeId: String, offset: Offset, rotation: Float, scale: Float) -> Unit,
    onChildClick: (String) -> Unit,
    onChildDoubleClick: (String) -> Unit,
    onChildTextChange: (String, String) -> Unit,
    onChildDeleteClick: (String) -> Unit,
) {
    val density = LocalDensity.current
    BoxWithConstraints(modifier) {
        val parentWidth = constraints.maxWidth
        val parentHeight = constraints.maxHeight
        println("Parent width: $parentWidth, parent height: $parentHeight")
        children.forEach { child ->
            var childWidth by remember(child.id) {
                mutableStateOf(0)
            }
            var childHeight by remember(child.id) {
                mutableStateOf(0)
            }
            
            val transformableState = rememberTransformableState { scaleChange, panChange, rotationChange ->
                val transform = child.transform
                val newRotation = transform.rotation + rotationChange
                
                val angle = newRotation * PI.toFloat() / 180f
                val cos = cos(angle)
                val sin = sin(angle)
                
                val rotatedPanX = panChange.x * cos - panChange.y * sin
                val rotatedPanY = panChange.x * sin + panChange.y * cos
                
                val newScale = (transform.scale * scaleChange).coerceIn(0.5f, 2f)
                
                val scaledWidth = childWidth * transform.scale
                val scaledHeight = childHeight * transform.scale
                
                val visualWidth = abs(scaledWidth * cos) + abs(scaledHeight * sin)
                val visualHeight = abs(scaledWidth * sin) + abs(scaledHeight * cos)
                
                val scaleOffsetX = (scaledWidth - childWidth) / 2
                val scaleOffsetY = (scaledHeight - childHeight) / 2
                
                val rotationOffsetX = (visualWidth - scaledWidth) / 2
                val rotationOffsetY = (visualHeight - scaledHeight) / 2
                
                val minX = scaleOffsetX + rotationOffsetX
                val maxX = parentWidth - childWidth - scaleOffsetX - rotationOffsetX
                val minY = scaleOffsetY + rotationOffsetY
                val maxY = parentHeight - childHeight - scaleOffsetY - rotationOffsetY
                val newOffset = Offset(
                    x = (transform.offsetRatioX * parentWidth + transform.scale * rotatedPanX).coerceIn(
                        minimumValue = minOf(minX, maxX),
                        maximumValue = maxOf(minX, maxX)
                    ).toFloat(),
                    y = (transform.offsetRatioY * parentHeight + transform.scale * rotatedPanY).coerceIn(
                        minimumValue = minOf(minY, maxY),
                        maximumValue = maxOf(minY, maxY)
                    ).toFloat(),
                )
                onChildTransformChanged(child.id, newOffset, newRotation, newScale)
            }
            Box(
                modifier = Modifier
                    .onSizeChanged {
                        childWidth = it.width
                        childHeight = it.height
                    }
                    .graphicsLayer {
                        with(child.transform) {
                            translationX = offsetRatioX * parentWidth
                            translationY = offsetRatioY * parentHeight
                            rotationZ = rotation
                            scaleX = scale
                            scaleY = scale
                        }
                    }.transformable(transformableState)
            ) {
                MemeTextBox(
                    maxWidth = with(density) {
                        (parentWidth / child.transform.scale).toDp()
                    },
                    maxHeight = with(density) {
                        (parentHeight /  child.transform.scale).toDp()
                    },
                    memeText = child,
                    textBoxInteractionState = textBoxInteractionState,
                    onClick = {
                        onChildClick(child.id)
                    },
                    onDoubleClick = {
                        onChildDoubleClick(child.id)
                    },
                    onTextChange = {
                        onChildTextChange(child.id, it)
                    },
                    onDeleteClick = {
                        onChildDeleteClick(child.id)
                    },
                )
            }
        }
    }

}
