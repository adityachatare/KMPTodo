package com.adityachatare.kmptodo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform