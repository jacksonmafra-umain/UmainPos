package com.umain.pos.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val selected: Boolean = false,
)

@Composable
fun PosBottomNav(
    items: List<BottomNavItem>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .height(72.dp)
                .background(PosColors.bgSurface)
                .padding(top = 10.dp, start = 20.dp, end = 20.dp, bottom = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        items.forEach { item ->
            val color: Color = if (item.selected) PosColors.primary else PosColors.onSurfaceMuted
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(item.icon, contentDescription = item.label, tint = color, modifier = Modifier.size(22.dp))
                Text(
                    text = item.label,
                    color = color,
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        }
    }
}
