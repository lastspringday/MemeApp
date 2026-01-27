package com.training.memeapp.gallery.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.training.memeapp.core.presentation.MemeTemplate
import com.training.memeapp.core.presentation.memeTemplates
import memeapp.composeapp.generated.resources.Res
import memeapp.composeapp.generated.resources.meme_templates
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemeGalleryScreen(onMemeTemplateSelected: (MemeTemplate) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(stringResource(Res.string.meme_templates))
            })
        }
    ) { innerPadding ->
        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Adaptive(minSize = 150.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalItemSpacing = 10.dp,
            contentPadding = PaddingValues(
                start = innerPadding.calculateLeftPadding(LayoutDirection.Ltr) + 8.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                end = innerPadding.calculateRightPadding(LayoutDirection.Ltr) + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 8.dp),
        ) {
            items(
                items = memeTemplates,
                key = { it.id }
            ) { memeTemplate ->
                Card(elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                    onClick = { onMemeTemplateSelected(memeTemplate) },) {
                    Image(
                        painter = painterResource(resource = memeTemplate.drawable),
                        contentDescription = memeTemplate.id,
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun MemeGalleryScreenPreview() {
    MemeGalleryScreen(onMemeTemplateSelected = {})
}
