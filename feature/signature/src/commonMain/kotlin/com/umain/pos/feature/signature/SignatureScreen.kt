package com.umain.pos.feature.signature

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosSpacing
import com.umain.pos.ui.PosCloseBar
import com.umain.pos.ui.PosPrimaryButton
import com.umain.pos.ui.SignatureCanvas

@Composable
fun SignatureScreen(onClose: () -> Unit, onConfirm: () -> Unit) {
    var hasStrokes by remember { mutableStateOf(false) }
    Column(
        Modifier.fillMaxSize().background(PosColors.bgApp),
        verticalArrangement = Arrangement.spacedBy(0.dp),
    ) {
        PosCloseBar(title = "Purchase", onClose = onClose)
        Spacer(Modifier.padding(top = 24.dp))
        Text(
            "Draw your signature",
            color = PosColors.onSurface,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        Spacer(Modifier.padding(top = 16.dp))

        SignatureCanvas(
            onStrokesChanged = { hasStrokes = it },
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = PosSpacing.x20),
        )

        Spacer(Modifier.padding(top = 16.dp))
        PosPrimaryButton(
            label = "Confirm Signature",
            onClick = onConfirm,
            enabled = hasStrokes,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 20.dp),
        )
    }
}
