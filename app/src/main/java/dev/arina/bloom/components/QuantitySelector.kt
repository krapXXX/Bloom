package dev.arina.bloom.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun QuantitySelector(
    quantity: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {

    Row(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = Color(0xFFE5E5E5),
                shape = CircleShape
            )
            .padding(horizontal = 2.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(
            onClick = onDecrease,
            enabled = quantity > 1,
            modifier = Modifier.size(44.dp)
        ) {

            Icon(
                imageVector = Icons.Outlined.Remove,
                contentDescription = "Зменшити кількість",
                modifier = Modifier.size(20.dp)
            )
        }

        Box(
            modifier = Modifier.width(28.dp),
            contentAlignment = Alignment.Center
        ) {

            AnimatedContent(
                targetState = quantity,
                label = "QuantityAnimation"
            ) { value ->

                Text(
                    text = value.toString(),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        IconButton(
            onClick = onIncrease,
            enabled = quantity < 99,
            modifier = Modifier.size(44.dp)
        ) {

            Icon(
                imageVector = Icons.Outlined.Add,
                contentDescription = "Збільшити кількість",
                modifier = Modifier.size(20.dp)
            )
        }
    }
}