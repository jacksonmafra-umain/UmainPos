package com.umain.pos

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

/** Called from Swift (`iosApp/ContentView.swift`) to produce the Compose root view controller. */
fun MainViewController(): UIViewController = ComposeUIViewController {
    App()
}
