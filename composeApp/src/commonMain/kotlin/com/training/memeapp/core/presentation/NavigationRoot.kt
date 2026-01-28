package com.training.memeapp.core.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.training.memeapp.editor.presentation.MemeEditorRoot
import com.training.memeapp.gallery.presentation.MemeGalleryScreen

@Composable
fun NavigationRoot() {
    val navController: NavController = rememberNavController()
    NavHost(navController = navController,
        startDestination = Route.MemeGallery) {
        composable<Route.MemeGallery> {
            MemeGalleryScreen(onMemeTemplateSelected = { memeTemplate ->
                navController.navigate(
                    Route.MemeEditor(memeTemplate.id)
                )
            })
        }
        composable<Route.MemeEditor> {
            MemeEditorRoot()
        }
    
    
    }
}