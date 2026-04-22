package com.umain.pos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.UmainPosTheme

@Composable
fun App() {
    UmainPosTheme {
        // The Activity enables edge-to-edge; paint our app background out to the hardware
        // edges (so the status bar / gesture pill blend in), then inset the interactive
        // content by `safeDrawingPadding()` so it doesn't get clipped by the system bars.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(PosColors.bgApp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding(),
            ) {
                AppNav()
            }
        }
    }
}
