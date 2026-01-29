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

@Composable
fun DraggableContainer(
    modifier: Modifier = Modifier,
    children: List<MemeText>,
    textBoxInteractionState: TextBoxInteractionState,
    onChildTransformChanged: (textMemeId: String, offset: Offset, scale: Float, rotation: Float) -> Unit,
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
                val newScale = child.transform.scale * scaleChange.coerceIn(0.5f, 2f)
                val newRotation = child.transform.rotation + rotationChange
                val newOffset = Offset(child.transform.offsetRatioX * parentWidth + panChange.x,
                    child.transform.offsetRatioY * parentHeight + panChange.y)
                onChildTransformChanged(child.id, newOffset, newScale, newRotation)
            }
            Box(
                modifier = Modifier
                    .onSizeChanged {
                        childWidth = it.width
                        childHeight = it.height
                    }
                    .graphicsLayer {
                        with(child.transform) {
                            translationX = offsetRatioY * parentWidth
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
