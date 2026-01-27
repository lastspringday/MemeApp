package com.training.memeapp.core.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import memeapp.composeapp.generated.resources.Res
import memeapp.composeapp.generated.resources.impact
import memeapp.composeapp.generated.resources.manrope
import org.jetbrains.compose.resources.Font

object Fonts {
    val Manrope @Composable get() = FontFamily(
        Font(Res.font.manrope, FontWeight.Normal))
    val Impact @Composable get() = FontFamily(
        Font(Res.font.impact, FontWeight.Normal))
}