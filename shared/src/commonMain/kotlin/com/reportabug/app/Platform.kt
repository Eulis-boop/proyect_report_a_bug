package com.reportabug.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform