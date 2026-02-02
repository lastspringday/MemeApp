package com.training.memeapp.editor.data

import androidx.compose.ui.unit.IntSize
import com.training.memeapp.editor.domain.MemeExporter
import com.training.memeapp.editor.domain.SaveToStorageStrategy
import com.training.memeapp.editor.presentation.MemeText

expect class PlatformMemeExporter: MemeExporter {
    override suspend fun exportMeme(
        backgroundImageBytes: ByteArray,
        memeTexts: List<MemeText>,
        templateSize: IntSize,
        saveToStorageStrategy: SaveToStorageStrategy,
        fileName: String
    ): Result<String>
}