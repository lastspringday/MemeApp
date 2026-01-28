package com.training.memeapp

import androidx.compose.runtime.Composable
import com.training.memeapp.core.presentation.NavigationRoot
import com.training.memeapp.core.theme.MemeCreatorTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MemeCreatorTheme {
        NavigationRoot()
    }
}