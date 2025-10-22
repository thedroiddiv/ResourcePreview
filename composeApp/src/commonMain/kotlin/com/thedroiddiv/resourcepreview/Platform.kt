package com.thedroiddiv.resourcepreview

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform