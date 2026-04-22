package com.umain.pos.ui

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius
import com.umain.pos.designsystem.PosSpacing
import com.umain.pos.model.Category
import com.umain.pos.model.CategoryColor

fun CategoryColor.toBackground(): Color =
    when (this) {
        CategoryColor.Green -> PosColors.catGreen
        CategoryColor.Blue -> PosColors.catBlue
        CategoryColor.Red -> PosColors.catRed
        CategoryColor.Yellow -> PosColors.catYellow
        CategoryColor.Gray -> PosColors.catGray
    }

fun CategoryColor.toForeground(): Color = if (this == CategoryColor.Yellow) Color(0xFF111827) else PosColors.onSurface

@Composable
fun CategoryTile(
    category: Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        if (pressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh),
        label = "tile-scale",
        finishedListener = { pressed = false },
    )
    val bg = category.color.toBackground()
    val fg = category.color.toForeground()
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .height(56.dp)
                .scale(scale)
                .background(bg, RoundedCornerShape(PosRadius.md))
                .clickable {
                    pressed = true
                    onClick()
                }.padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Spacer(Modifier.size(10.dp).background(fg, CircleShape))
        Spacer(Modifier.width(PosSpacing.x8))
        Text(
            text = category.name,
            color = fg,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
        )
    }
}
