package com.umain.pos.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius
import com.umain.pos.model.Currency

@Composable
fun CurrencyPill(
    currency: Currency,
    selected: Boolean,
    onClick: () -> Unit,
    flagColor: Color,
    modifier: Modifier = Modifier,
) {
    val borderColor by animateColorAsState(
        if (selected) PosColors.primary else PosColors.divider,
        tween(150),
        label = "pill-border",
    )
    Row(
        modifier =
            modifier
                .height(40.dp)
                .border(BorderStroke(if (selected) 1.5.dp else 1.dp, borderColor), RoundedCornerShape(PosRadius.pill))
                .background(Color.Transparent, RoundedCornerShape(PosRadius.pill))
                .clickable { onClick() }
                .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Spacer(Modifier.size(20.dp).background(flagColor, CircleShape))
        Spacer(Modifier.width(8.dp))
        Text(
            text = currency.code,
            color = PosColors.onSurface,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
        )
    }
}

@Composable
fun FxRateChip(
    text: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .height(28.dp)
                .background(PosColors.bgElevated, RoundedCornerShape(PosRadius.pill))
                .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = text,
            color = PosColors.onSurfaceMuted,
            style = MaterialTheme.typography.labelSmall,
        )
    }
}
