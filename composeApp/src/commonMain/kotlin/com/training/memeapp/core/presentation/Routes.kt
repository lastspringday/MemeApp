package com.training.memeapp.core.presentation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object MemeGallery: Route
    @Serializable
    data class MemeEditor(val memeTemplateId: String): Route
}

