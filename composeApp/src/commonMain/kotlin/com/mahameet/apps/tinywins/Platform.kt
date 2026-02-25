package com.mahameet.apps.tinywins

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform