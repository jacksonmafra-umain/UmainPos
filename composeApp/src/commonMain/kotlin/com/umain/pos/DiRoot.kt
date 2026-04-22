package com.umain.pos

import com.umain.pos.domain.domainModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

/**
 * Root Koin composition. Call this once at app startup — from [MainActivity] on Android and
 * from the iOS entry point that creates the ComposeUIViewController.
 */
fun initKoin(configure: KoinApplication.() -> Unit = {}) {
    startKoin {
        configure()
        modules(domainModule)
    }
}
