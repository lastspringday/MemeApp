package com.training.memeapp.editor.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import com.training.memeapp.editor.presentation.util.rememberFillTextStyle
import com.training.memeapp.editor.presentation.util.rememberStrokeTextStyle

@Composable
fun OutlinedImpactTextField(
    text: String,
    onTextChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    strokeTextStyle: TextStyle = rememberStrokeTextStyle(),
    fillTextStyle: TextStyle = rememberFillTextStyle(),
    maxWidth: Dp? = null,
    maxHeight: Dp? = null
) {
    val measurer = rememberTextMeasurer()
    val constraints = calculateTextConstraints(maxWidth, maxHeight)
    val textLayoutResult = remember(text, constraints, strokeTextStyle) {
        measurer.measure(
            text = text,
            style = strokeTextStyle,
            constraints = constraints)
    }
    val textBoundingSize = with (LocalDensity.current) {
        DpSize(
            width = textLayoutResult.size.width.toDp(),
            height = textLayoutResult.size.height.toDp()
        )
    }

    BasicTextField(
        value = text,
        onValueChange = onTextChange,
        modifier = modifier.size(textBoundingSize),
        cursorBrush = SolidColor(Color.White),
        singleLine = false,
        textStyle = fillTextStyle,
        /*decorationBox = { innerTextField ->
            Text(
                text = text,
                style = strokeTextStyle
            )
            innerTextField()
        }*/
    )
}

@Composable
private fun calculateTextConstraints(maxWidth: Dp?, maxHeight: Dp?): Constraints {
    val density = LocalDensity.current
    return with(density) {
        Constraints(
            maxWidth = maxWidth?.roundToPx() ?: Constraints.Infinity,
            maxHeight = maxHeight?.roundToPx() ?: Constraints.Infinity
        )
    }
}