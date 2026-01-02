package com.example.blolmultiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform