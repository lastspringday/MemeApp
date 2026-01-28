package com.training.memeapp.editor.presentation

data class MemeText(
    val id: Int,
    val text: String,
    val fontSize: Float = 36f,
    val transform: MemeTextTransform = MemeTextTransform()
)

data class MemeTextTransform(
    val offsetRatioX: Float = 0f,
    val offsetRatioY: Float = 0f,
    val rotation: Float = 0f,
    val scale: Float = 1f
)