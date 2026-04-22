package com.umain.pos.ui

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius

/**
 * Keypad button with a scale pulse on tap (120ms spring) — matches the §A.4 motion spec.
 */
@Composable
fun KeypadKey(
    label: String?,
    isBackspace: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        if (pressed) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh),
        label = "keypad-scale",
        finishedListener = { pressed = false },
    )
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .height(72.dp)
                .scale(scale)
                .background(PosColors.bgKeypadKey, RoundedCornerShape(PosRadius.md))
                .clickable {
                    pressed = true
                    onClick()
                },
        contentAlignment = Alignment.Center,
    ) {
        if (isBackspace) {
            Icon(
                Icons.AutoMirrored.Filled.Backspace,
                contentDescription = "Backspace",
                tint = PosColors.onSurface,
                modifier = Modifier.size(22.dp),
            )
        } else if (label != null) {
            Text(
                text = label,
                fontSize = 30.sp,
                fontWeight = FontWeight.Medium,
                color = PosColors.onSurface,
            )
        }
    }
}
