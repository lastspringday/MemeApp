package com.training.memeapp.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.training.memeapp.editor.presentation.MemeEditorRoot
import com.training.memeapp.gallery.presentation.MemeGalleryScreen

@Composable
fun NavigationRoot() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Route.MemeGallery
    ) {
        composable<Route.MemeGallery> {
            MemeGalleryScreen(onMemeTemplateSelected = { memeTemplate ->
                navController.navigate(
                    Route.MemeEditor(memeTemplate.id)
                )
            })
        }
        composable<Route.MemeEditor> {
            val id = it.toRoute<Route.MemeEditor>().memeTemplateId
            val template = remember {
                memeTemplates.first { templateId -> templateId.id == id }
            }
            MemeEditorRoot(
                onBackClick = {
                    navController.popBackStack()
                },
                memeTemplate = template)
        }
    }
}