package com.training.memeapp.editor.presentation

import androidx.compose.ui.unit.IntSize

data class MemeEditorState(
    val templateSize: IntSize = IntSize.Zero,
    val isLeavingWithoutSaving: Boolean = false,
    val textBoxInteractionState: TextBoxInteractionState = TextBoxInteractionState.None,
    val textBoxes: List<MemeText> = emptyList()
)

sealed interface TextBoxInteractionState {
    object None : TextBoxInteractionState
    data class Selected(val textBoxId: Int) : TextBoxInteractionState
    data class Editing(val textBoxId: Int) : TextBoxInteractionState
}