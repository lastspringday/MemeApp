package com.training.memeapp.editor.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.adaptive.currentWindowSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.training.memeapp.core.presentation.MemeTemplate
import com.training.memeapp.core.theme.MemeCreatorTheme
import com.training.memeapp.editor.presentation.components.BottomBar
import com.training.memeapp.editor.presentation.components.ConfirmationDialog
import com.training.memeapp.editor.presentation.components.ConfirmationDialogConfig
import com.training.memeapp.editor.presentation.components.DraggableContainer
import memeapp.composeapp.generated.resources.Res
import memeapp.composeapp.generated.resources.cancel
import memeapp.composeapp.generated.resources.leave
import memeapp.composeapp.generated.resources.leave_editor_message
import memeapp.composeapp.generated.resources.leave_editor_title
import memeapp.composeapp.generated.resources.meme_template_01
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MemeEditorRoot(
    memeTemplate: MemeTemplate,
    onBackClick: () -> Unit,
    viewModel: MemeEditorViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.hasLeftEditor) {
        if(state.hasLeftEditor) {
            onBackClick()
        }
    }
    
    MemeEditorScreen(
        memeTemplate = memeTemplate,
        state = state,
        onAction = viewModel::onAction
    )
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun MemeEditorScreen(
    memeTemplate: MemeTemplate,
    state: MemeEditorState,
    onAction: (MemeEditorAction) -> Unit,
) {
    BackHandler(enabled = !state.isLeavingWithoutSaving) {
        onAction(MemeEditorAction.OnGoBackClick)
    }
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures {
                    onAction(MemeEditorAction.OnTapOutsideSelectedText)
                }
            },
        bottomBar = {
            BottomBar(
                onAddTextClick = {
                    onAction(MemeEditorAction.OnAddTextBoxClick)
                },
                onSaveClick = {
                    onAction(MemeEditorAction.OnSaveMemeClicked(memeTemplate))
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            val windowSize = currentWindowSize()
            Box {
                
                Image(
                    painter = painterResource(memeTemplate.drawable),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().onSizeChanged {
                        onAction(MemeEditorAction.OnContainerSizeChange(it))
                    },
                    contentScale = ContentScale.FillWidth
                )
                DraggableContainer(
                    children = state.memeTexts,
                    textBoxInteractionState = state.textBoxInteractionState,
                    onChildTransformChanged = { id, offset, rotation, scale ->
                        onAction(MemeEditorAction.OnMemeTextTransformChange(
                            textBoxId = id,
                            offset = offset,
                            rotation = rotation,
                            scale = scale
                        ))
                    },
                    onChildClick = {
                        onAction(MemeEditorAction.OnSelectMemeText(it))
                    },
                    onChildDoubleClick = {
                        onAction(MemeEditorAction.OnEditMemeText(it))
                    },
                    onChildTextChange = { id, text ->
                        onAction(MemeEditorAction.OnUpdateMemeText(id, text))
                    },
                    onChildDeleteClick = {
                        onAction(MemeEditorAction.OnDeleteMemeText(it))
                    },
                    modifier = Modifier
                        .matchParentSize()
                )
            }
            
            IconButton(
                onClick = {
                    onAction(MemeEditorAction.OnGoBackClick)
                },
                modifier = Modifier
                    .align(Alignment.TopStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            
        }
        if(state.isLeavingWithoutSaving) {
            ConfirmationDialog(
                config = ConfirmationDialogConfig(
                    title = stringResource(Res.string.leave_editor_title),
                    message = stringResource(Res.string.leave_editor_message),
                    confirmButtonText = stringResource(Res.string.leave),
                    cancelButtonText = stringResource(Res.string.cancel),
                    confirmButtonColor = MaterialTheme.colorScheme.secondary
                ),
                onConfirm = {
                    onAction(MemeEditorAction.OnConfirmLeaveWithoutSaving)
                },
                onDismiss = {
                    onAction(MemeEditorAction.OnDismissLeaveWithoutSaving)
                }
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MemeCreatorTheme {
        MemeEditorScreen(
            memeTemplate = MemeTemplate(
                "meme_template_01",
                Res.drawable.meme_template_01
            ),
            state = MemeEditorState(),
            onAction = {}
        )
    }
}