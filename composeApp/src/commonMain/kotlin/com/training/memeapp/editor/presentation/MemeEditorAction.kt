package com.training.memeapp.editor.presentation

import androidx.compose.ui.unit.IntSize
import com.training.memeapp.core.presentation.MemeTemplate

sealed interface MemeEditorAction {
    data object OnGoBackClick: MemeEditorAction
    data object OnConfirmLeaveWithoutSaving: MemeEditorAction
    data object OnDismissLeaveWithoutSaving: MemeEditorAction
    data class OnSaveMemeClicked(val memeTemplate: MemeTemplate): MemeEditorAction
    data object OnTapOutsideSelectedText: MemeEditorAction
    data object OnAddTextBoxClick: MemeEditorAction
    data class OnSelectMemeText(val textBoxId: Int): MemeEditorAction
    data class OnEditMemeText(val textBoxId: Int): MemeEditorAction
    data class OnUpdateMemeText(val textBoxId: Int, val text: String): MemeEditorAction
    data class OnDeleteMemeText(val textBoxId: Int): MemeEditorAction
    data class OnMemeTextTransformChange(val textBoxId: Int, val transform: MemeTextTransform): MemeEditorAction
    data class OnContainerSizeChange(val textBoxId: Int, val size: IntSize): MemeEditorAction
    data class OnMemeTextFontSizeChange(val textBoxId: Int, val fontSize: Float): MemeEditorAction
}