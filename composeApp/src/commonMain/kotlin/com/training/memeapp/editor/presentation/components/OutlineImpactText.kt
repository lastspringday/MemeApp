package com.training.memeapp.editor.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.training.memeapp.core.theme.MemeCreatorTheme
import com.training.memeapp.editor.presentation.util.rememberFillTextStyle
import com.training.memeapp.editor.presentation.util.rememberStrokeTextStyle
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun OutlinedImpactText(
    text: String,
    modifier: Modifier = Modifier,
    strokeTextStyle: TextStyle,
    fillTextStyle: TextStyle
) {
    Box(modifier = modifier) {
        Text(
            text = text,
            style = strokeTextStyle
        )
        Text(
            text = text,
            style = fillTextStyle
        )

    }
}

@Composable
@Preview
fun OutlinedImpactTextPreview() {
    MemeCreatorTheme {
        OutlinedImpactText(
            text = "FUCKING MEME!",
            strokeTextStyle = rememberStrokeTextStyle(),
            fillTextStyle = rememberFillTextStyle()
        )
    }
}