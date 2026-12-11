package dev.arina.bloom.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp

@Composable
fun ProductTopBar(
    isFavorite: Boolean,
    cartCount: Int,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onCartClick: () -> Unit
) {

    val heartScale by animateFloatAsState(
        targetValue = if (isFavorite) 1.15f else 1f,
        label = "HeartScale"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .padding(horizontal = 12.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(
            onClick = onBackClick
        ) {
            Icon(
                imageVector =
                    Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = "Назад"
            )
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        IconButton(
            onClick = onFavoriteClick
        ) {

            Icon(
                imageVector = if (isFavorite)
                    Icons.Filled.Favorite
                else
                    Icons.Outlined.FavoriteBorder,

                contentDescription = if (isFavorite)
                    "Видалити з обраного"
                else
                    "Додати в обране",

                modifier = Modifier.scale(heartScale)
            )
        }

        IconButton(
            onClick = onCartClick
        ) {

            BadgedBox(
                badge = {

                    if (cartCount > 0) {

                        Badge {

                            AnimatedContent(
                                targetState = cartCount,
                                label = "ProductCartCount"
                            ) { count ->

                                Text(count.toString())
                            }
                        }
                    }
                }
            ) {

                Icon(
                    imageVector = Icons.Outlined.ShoppingBag,
                    contentDescription = "Кошик"
                )
            }
        }
    }
}