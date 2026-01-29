package com.training.memeapp.editor.presentation

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.IntSize
import com.training.memeapp.core.presentation.MemeTemplate

sealed interface MemeEditorAction {
    data object OnGoBackClick: MemeEditorAction
    data object OnConfirmLeaveWithoutSaving: MemeEditorAction
    data object OnDismissLeaveWithoutSaving: MemeEditorAction
    data class OnSaveMemeClicked(val memeTemplate: MemeTemplate): MemeEditorAction
    data object OnTapOutsideSelectedText: MemeEditorAction
    data object OnAddTextBoxClick: MemeEditorAction
    data class OnSelectMemeText(val textBoxId: String): MemeEditorAction
    data class OnEditMemeText(val textBoxId: String): MemeEditorAction
    data class OnUpdateMemeText(val textBoxId: String, val text: String): MemeEditorAction
    data class OnDeleteMemeText(val textBoxId: String): MemeEditorAction
    data class OnMemeTextTransformChange(
        val textBoxId: String,
        val offset: Offset,
        val scale: Float,
        val rotation: Float): MemeEditorAction
    data class OnContainerSizeChange(val size: IntSize): MemeEditorAction
    data class OnMemeTextFontSizeChange(val textBoxId: String, val fontSize: Float): MemeEditorAction
}