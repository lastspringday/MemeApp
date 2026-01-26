package com.training.memeapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform