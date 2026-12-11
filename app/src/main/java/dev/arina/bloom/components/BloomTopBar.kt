package dev.arina.bloom.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BloomTopBar(
    cartCount: Int,
    onCartClick: () -> Unit
) {

    Column {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .padding(horizontal = 16.dp)
        ) {

            Text(
                text = "Bloom.",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 36.sp,
                color = MaterialTheme.colorScheme.onBackground,

                modifier = Modifier.align(
                    Alignment.Center
                )
            )

            IconButton(
                onClick = onCartClick,

                modifier = Modifier.align(
                    Alignment.CenterEnd
                )
            ) {

                BadgedBox(
                    badge = {

                        if (cartCount > 0) {

                            Badge(
                                containerColor = Color(0xFF171717),
                                contentColor = Color.White
                            ) {
                                Text(cartCount.toString())
                            }
                        }
                    }
                ) {

                    Icon(
                        imageVector = Icons.Outlined.ShoppingBag,
                        contentDescription = "Кошик",
                        modifier = Modifier.size(27.dp)
                    )
                }
            }
        }

        HorizontalDivider(
            color = Color(0xFFE5E5E5),
            thickness = 1.dp
        )
    }
}