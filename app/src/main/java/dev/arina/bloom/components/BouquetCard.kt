package dev.arina.bloom.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import dev.arina.bloom.model.Bouquet
@Composable
fun BouquetCard(
    bouquet: Bouquet,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val shape = RoundedCornerShape(20.dp)

    val heartScale = remember {
        Animatable(1f)
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .clip(shape)
            .background(Color.White)
            .border(
                width = 1.dp,
                color = Color(0xFFE5E5E5),
                shape = shape
            )
            .clickable(onClick = onClick)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.9f)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFF1F1F1))
        ) {

            AsyncImage(
                model = bouquet.imageUrl,
                contentDescription = bouquet.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            if (bouquet.isPopular) {

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White.copy(alpha = 0.9f)
                ) {
                    Text(
                        text = "Популярне",
                        fontSize = 10.sp,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        )
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 12.dp,
                    end = 4.dp,
                    top = 10.dp,
                    bottom = 10.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                Text(
                    text = bouquet.name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "${bouquet.price} ₴",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            IconButton(
                onClick = {

                    onFavoriteClick()

                    scope.launch {
                        heartScale.snapTo(1f)

                        heartScale.animateTo(
                            targetValue = 1.35f,
                            animationSpec = tween(120)
                        )

                        heartScale.animateTo(
                            targetValue = 1f,
                            animationSpec = tween(180)
                        )
                    }
                }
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

                    tint = Color(0xFF171717),

                    modifier = Modifier
                        .size(24.dp)
                        .scale(heartScale.value)
                )
            }
        }
    }
}