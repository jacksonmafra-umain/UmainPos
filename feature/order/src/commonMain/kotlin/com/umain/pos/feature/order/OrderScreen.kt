package com.umain.pos.feature.order

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Search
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
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius
import com.umain.pos.designsystem.PosSpacing
import com.umain.pos.model.MenuCatalog
import com.umain.pos.ui.BottomNavItem
import com.umain.pos.ui.CategoryTile
import com.umain.pos.ui.PosBottomNav

@Composable
fun OrderScreen(
    onFireOrder: (totalCents: Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    var fired by remember { mutableStateOf(false) }
    val totalCents = 8550L // demo static total — £85.50
    Column(
        modifier = modifier.fillMaxSize().background(PosColors.bgApp),
    ) {
        OrderHeader()
        TabsRow()
        SearchBar()
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = PosSpacing.x16),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            MenuCatalog.categories.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    row.forEach { cat ->
                        CategoryTile(cat, onClick = {}, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
        TotalBar(
            totalLabel = "$85.50",
            fired = fired,
            onFire = {
                fired = true
                onFireOrder(totalCents)
            },
        )
        PosBottomNav(
            items = listOf(
                BottomNavItem("Log out", Icons.AutoMirrored.Filled.Logout),
                BottomNavItem("Inventory", Icons.Default.Inventory2),
                BottomNavItem("Orders", Icons.Default.ListAlt, selected = true),
                BottomNavItem("Calendar", Icons.Default.CalendarToday),
                BottomNavItem("More", Icons.Default.MoreHoriz),
            ),
        )
    }
}

@Composable
private fun OrderHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = PosSpacing.x16),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, null, tint = PosColors.onSurface, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(8.dp))
            Text("Table 19", color = PosColors.onSurface, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.width(10.dp))
            Box(
                modifier = Modifier.size(22.dp).background(PosColors.bgElevated, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text("2", color = PosColors.onSurface, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Guest", color = PosColors.onSurfaceMuted, style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(10.dp))
            Spacer(Modifier.width(1.dp).height(14.dp).background(PosColors.divider))
            Spacer(Modifier.width(10.dp))
            Text("Ask AI", color = PosColors.primary, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold))
        }
    }
}

@Composable
private fun TabsRow() {
    Row(
        modifier = Modifier.fillMaxWidth().height(44.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Menu", color = PosColors.onSurface, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
        Spacer(Modifier.width(24.dp))
        Text("À la carte", color = PosColors.onSurfaceMuted, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun SearchBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = PosSpacing.x16, vertical = 6.dp)
            .height(40.dp)
            .background(PosColors.bgSurface, RoundedCornerShape(PosRadius.md))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Default.Search, null, tint = PosColors.onSurfaceMuted, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(10.dp))
        Text("Menu · à la carte", color = PosColors.onSurfaceMuted, style = MaterialTheme.typography.labelMedium)
    }
    Spacer(Modifier.height(12.dp))
}

@Composable
private fun TotalBar(totalLabel: String, fired: Boolean, onFire: () -> Unit) {
    val scale by animateFloatAsState(
        if (fired) 1.05f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium),
        label = "fire-scale",
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Total", color = PosColors.onSurfaceMuted, style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(8.dp))
            Text(totalLabel, color = PosColors.onSurface, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
        }
        Row(
            modifier = Modifier
                .scale(scale)
                .height(40.dp)
                .background(PosColors.danger, RoundedCornerShape(PosRadius.pill))
                .clickable { onFire() }
                .padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (fired) {
                Icon(Icons.Default.Check, null, tint = PosColors.onSurface, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text(
                if (fired) "Fired" else "Fire order",
                color = PosColors.onSurface,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            )
        }
    }
}
