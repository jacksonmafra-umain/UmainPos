package com.umain.pos.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius
import com.umain.pos.designsystem.PosSpacing

@Composable
fun PosPrimaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val bg by animateColorAsState(
        if (enabled) PosColors.primary else PosColors.divider,
        label = "primary-bg",
    )
    Row(
        modifier =
            modifier
                .height(48.dp)
                .background(bg, RoundedCornerShape(PosRadius.md))
                .clickable(enabled = enabled) { onClick() }
                .padding(horizontal = PosSpacing.x20),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = PosColors.onSurface,
        )
    }
}

@Composable
fun PosSecondaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
) {
    Row(
        modifier =
            modifier
                .height(48.dp)
                .border(BorderStroke(1.dp, PosColors.divider), RoundedCornerShape(PosRadius.md))
                .background(Color.Transparent, RoundedCornerShape(PosRadius.md))
                .clickable { onClick() }
                .padding(horizontal = PosSpacing.x20),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(PosSpacing.x8, Alignment.CenterHorizontally),
    ) {
        if (leadingIcon != null) {
            Icon(leadingIcon, contentDescription = null, tint = PosColors.onSurface)
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = PosColors.onSurface,
        )
    }
}
