package com.fbla.scheduler

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
