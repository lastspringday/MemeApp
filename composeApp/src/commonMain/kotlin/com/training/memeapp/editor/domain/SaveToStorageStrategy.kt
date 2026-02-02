package com.training.memeapp.editor.domain

interface SaveToStorageStrategy {
    fun getFilePath(fileName: String): String
}