package dev.arina.bloom.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoryItem(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected)
            Color(0xFF171717)
        else
            Color(0xFFF1F1F1),
        label = "CategoryBackground"
    )

    val contentColor by animateColorAsState(
        targetValue = if (selected)
            Color.White
        else
            Color(0xFF171717),
        label = "CategoryContent"
    )

    val scale by animateFloatAsState(
        targetValue = if (selected) 0.95f else 1f,
        label = "CategoryScale"
    )

    Column(
        modifier = Modifier
            .width(88.dp)
            .height(100.dp)
            .scale(scale)
            .clip(RoundedCornerShape(22.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = contentColor,
            modifier = Modifier.size(30.dp)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = title,
            color = contentColor,
            fontSize = 12.sp,
            maxLines = 1
        )
    }
}