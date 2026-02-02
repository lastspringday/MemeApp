package com.training.memeapp.editor.presentation

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.IntSize
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.training.memeapp.core.presentation.MemeTemplate
import com.training.memeapp.editor.domain.MemeExporter
import com.training.memeapp.editor.domain.SaveToStorageStrategy
import com.training.memeapp.editor.presentation.util.PlatformShareSheet
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getDrawableResourceBytes
import org.jetbrains.compose.resources.getSystemResourceEnvironment
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class MemeEditorViewModel(
    private val memeExporter: MemeExporter,
    private val storageStrategy: SaveToStorageStrategy,
    private val shareSheet: PlatformShareSheet) : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(MemeEditorState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                /** Load initial data here **/
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = MemeEditorState()
        )

    fun onAction(action: MemeEditorAction) {
        when (action) {
            MemeEditorAction.OnAddTextBoxClick -> addTextBox()
            MemeEditorAction.OnConfirmLeaveWithoutSaving -> confirmLeave()
            is MemeEditorAction.OnContainerSizeChange -> updateContainerSize(action.size)
            is MemeEditorAction.OnDeleteMemeText -> deleteMemeText(action.textBoxId)
            MemeEditorAction.OnDismissLeaveWithoutSaving -> dismissConfirmLeaveDialog()
            is MemeEditorAction.OnEditMemeText -> editMemeText(action.textBoxId)
            MemeEditorAction.OnGoBackClick -> attemptToGoBack()
            is MemeEditorAction.OnMemeTextFontSizeChange -> TODO()
            is MemeEditorAction.OnMemeTextTransformChange -> transformMemeText(action.textBoxId, action.offset, action.scale, action.rotation)
            is MemeEditorAction.OnSaveMemeClicked -> saveMeme(action.memeTemplate)
            is MemeEditorAction.OnSelectMemeText -> selectMemeText(action.textBoxId)
            MemeEditorAction.OnTapOutsideSelectedText -> unselectMemeText()
            is MemeEditorAction.OnUpdateMemeText -> updateMemeText(action.textBoxId, action.text)
        
        }
    }
    
    private fun saveMeme(memeTemplate: MemeTemplate) {
        viewModelScope.launch {
            memeExporter
                .exportMeme(
                    backgroundImageBytes = getDrawableResourceBytes(
                        environment = getSystemResourceEnvironment(),
                        resource = memeTemplate.drawable
                    ),
                    memeTexts = state.value.memeTexts,
                    templateSize = state.value.templateSize,
                    saveToStorageStrategy = storageStrategy
                )
                .onSuccess { result ->
                    println("Hurray $result")
                    shareSheet.shareFile(result)
                }
                .onFailure {
                    it.printStackTrace()
                }
        }
    }
    
    private fun dismissConfirmLeaveDialog() {
        _state.update { it.copy(
            isLeavingWithoutSaving = false
        ) }
    }
    
    
    private fun confirmLeave() {
        _state.update { it.copy(
            hasLeftEditor = true
        ) }
    }
    
    private fun attemptToGoBack() {
        if(state.value.memeTexts.isEmpty()) {
            _state.update { it.copy(
                hasLeftEditor = true
            ) }
        } else {
            _state.update { it.copy(
                isLeavingWithoutSaving = true
            ) }
        }
    }
    
    private fun transformMemeText(
        id: String,
        offset: Offset,
        scale: Float,
        rotation: Float
    ) {
        _state.update {
            val (width, height) = it.templateSize
            println("Width: $width, height: $height")
            println("Offset: $offset")
            println("Scale: $scale")
            println("Rotation: $rotation")
            println("MemeTexts 1: ${it.memeTexts}")
            it.copy(
                memeTexts = it.memeTexts.map { memeText ->
                        if (memeText.id == id) {
                            memeText.copy(transform = memeText.transform.copy(
                                offsetRatioX = offset.x / width,
                                offsetRatioY = offset.y / height,
                                rotation = rotation,
                                scale = scale
                            ))
                        } else memeText
                }
            )
        }
    }
    
    private fun addTextBox() {
        val id = Uuid.random().toString()
        
        val memeText = MemeText(
            id = id,
            text = "TAP TO EDIT",
            transform = MemeTextTransform(
                offsetRatioX = 0.25f,
                offsetRatioY = 0.25f)
        )
        println(memeText)
        _state.update {
            it.copy(
                memeTexts = it.memeTexts + memeText,
                textBoxInteractionState = TextBoxInteractionState.Selected(id)
            )
        }
    }
    
    private fun deleteMemeText(id: String) {
        _state.update {
            it.copy(
                memeTexts = it.memeTexts.filter { memeText ->
                    memeText.id != id
                }
            )
        }
    }
    
    private fun editMemeText(id: String) {
        _state.update {
            it.copy(
                textBoxInteractionState = TextBoxInteractionState.Editing(id)
            )
        }
    }
    
    private fun updateMemeText(id: String, text: String) {
        _state.update {
            it.copy(
                memeTexts = it.memeTexts.map { memeText ->
                    if (memeText.id == id) {
                        memeText.copy(text = text)
                    } else memeText
                }
            )
        }
    }
    
    private fun selectMemeText(id: String) {
        _state.update {
            it.copy(
                textBoxInteractionState = TextBoxInteractionState.Selected(id)
            )
        }
    }
    
    private fun updateContainerSize(size: IntSize) {
        _state.update {
            it.copy(
                templateSize = size
            )
        }
    }
    
    private fun unselectMemeText() {
        _state.update {
            it.copy(
                textBoxInteractionState = TextBoxInteractionState.None
            )
        }
    }
    
}