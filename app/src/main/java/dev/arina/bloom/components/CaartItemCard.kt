package dev.arina.bloom.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import dev.arina.bloom.model.CartItem

@Composable
fun CartItemCard(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),

        horizontalArrangement =
            Arrangement.spacedBy(16.dp),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        // Фотографія товару

        AsyncImage(
            model = item.bouquet.imageUrl,

            contentDescription = item.bouquet.name,

            contentScale = ContentScale.Crop,

            modifier = Modifier
                .width(105.dp)
                .height(130.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Column(
            modifier = Modifier.weight(1f),

            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {

            // Назва та видалення

            Row(
                modifier = Modifier.fillMaxWidth(),

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Text(
                    text = item.bouquet.name,

                    fontFamily = FontFamily.Serif,

                    fontSize = 23.sp,

                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = onRemove,

                    modifier = Modifier.size(32.dp)
                ) {

                    Icon(
                        imageVector =
                            Icons.Outlined.DeleteOutline,

                        contentDescription = "Видалити",

                        tint = Color.Gray
                    )
                }
            }

            Text(
                text = "${item.bouquet.price} ₴ за одиницю",

                fontSize = 12.sp,

                color = Color.Gray
            )

            Spacer(Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),

                verticalAlignment =
                    Alignment.CenterVertically,

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                // Зміна кількості

                Row(
                    modifier = Modifier.border(
                        width = 1.dp,
                        color = Color.LightGray,
                        shape = RoundedCornerShape(50)
                    ),

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    IconButton(
                        onClick = onDecrease,

                        modifier = Modifier.size(36.dp)
                    ) {

                        Text(
                            text = "−",
                            fontSize = 22.sp
                        )
                    }

                    Text(
                        text = item.quantity.toString(),

                        fontSize = 16.sp,

                        fontWeight = FontWeight.Medium
                    )

                    IconButton(
                        onClick = onIncrease,

                        modifier = Modifier.size(36.dp)
                    ) {

                        Text(
                            text = "+",
                            fontSize = 22.sp
                        )
                    }
                }

                Text(
                    text = "${item.totalPrice} ₴",

                    fontSize = 17.sp,

                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}