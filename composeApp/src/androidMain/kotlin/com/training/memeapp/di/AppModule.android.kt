package com.training.memeapp.di

import com.training.memeapp.editor.data.CacheStorageStrategy
import com.training.memeapp.editor.data.PlatformMemeExporter
import com.training.memeapp.editor.domain.MemeExporter
import com.training.memeapp.editor.domain.SaveToStorageStrategy
import com.training.memeapp.editor.presentation.util.PlatformShareSheet
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformAppModule = module {
    factoryOf(::PlatformMemeExporter) bind MemeExporter::class
    factoryOf(::CacheStorageStrategy) bind SaveToStorageStrategy::class
    factoryOf(::PlatformShareSheet)
}