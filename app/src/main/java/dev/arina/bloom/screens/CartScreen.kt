package dev.arina.bloom.screens

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.arina.bloom.components.CartItemCard
import dev.arina.bloom.model.CartItem

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    onIncrease: (Int) -> Unit,
    onDecrease: (Int) -> Unit,
    onRemove: (Int) -> Unit,
    onContinueShopping: () -> Unit,
    onCheckout: () -> Unit,
    modifier: Modifier = Modifier
) {

    val totalPrice = cartItems.sumOf {
        it.totalPrice
    }

    val totalQuantity = cartItems.sumOf {
        it.quantity
    }

    val animatedTotal by animateIntAsState(
        targetValue = totalPrice,

        animationSpec = tween(350),

        label = "cartTotal"
    )

    if (cartItems.isEmpty()) {

        EmptyCart(
            onContinueShopping = onContinueShopping,

            modifier = modifier
        )

    } else {

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(
                    MaterialTheme.colorScheme.background
                )
        ) {

            // Список товарів

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),

                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 20.dp
                )
            ) {

                item {

                    Text(
                        text = "Ваш кошик",

                        fontFamily = FontFamily.Serif,

                        fontSize = 36.sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Товарів у кошику: $totalQuantity",

                        fontSize = 14.sp,

                        color = Color.Gray
                    )

                    Spacer(Modifier.height(24.dp))
                }

                items(
                    items = cartItems,

                    key = { it.bouquet.id }

                ) { item ->

                    CartItemCard(
                        item = item,

                        onIncrease = {
                            onIncrease(item.bouquet.id)
                        },

                        onDecrease = {
                            onDecrease(item.bouquet.id)
                        },

                        onRemove = {
                            onRemove(item.bouquet.id)
                        },

                        modifier = Modifier.animateItem()
                    )

                    HorizontalDivider(
                        color = Color(0xFFE5E5E5)
                    )
                }
            }

            // Нижня частина кошика

            Surface(
                modifier = Modifier.fillMaxWidth(),

                color = MaterialTheme.colorScheme.surface,

                shadowElevation = 8.dp,

                shape = RoundedCornerShape(
                    topStart = 24.dp,
                    topEnd = 24.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(14.dp)
                ) {

                    Text(
                        text = "Ваше замовлення",

                        fontFamily = FontFamily.Serif,

                        fontSize = 26.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Товари ($totalQuantity)",

                            color = Color.Gray
                        )

                        Text("$totalPrice ₴")
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Доставка",

                            color = Color.Gray
                        )

                        Text(
                            text = "При оформленні",

                            fontSize = 14.sp
                        )
                    }

                    HorizontalDivider(
                        color = Color(0xFFE5E5E5)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),

                        verticalAlignment =
                            Alignment.CenterVertically,

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "До сплати",

                            fontSize = 18.sp,

                            fontWeight = FontWeight.Medium
                        )

                        Text(
                            text = "$animatedTotal ₴",

                            fontSize = 28.sp,

                            fontWeight = FontWeight.Bold
                        )
                    }

                    Button(
                        onClick = onCheckout,

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF171717),

                            contentColor = Color.White
                        )
                    ) {

                        Text(
                            text = "Оформити замовлення",

                            fontSize = 16.sp
                        )

                        Spacer(Modifier.width(12.dp))

                        Icon(
                            imageVector =
                                Icons.Outlined.ArrowForward,

                            contentDescription = null
                        )
                    }

                    TextButton(
                        onClick = onContinueShopping,

                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Продовжити покупки",

                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyCart(
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    color = Color(0xFFF0F0F0),

                    shape = RoundedCornerShape(50)
                ),

            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Outlined.ShoppingBag,

                contentDescription = null,

                modifier = Modifier.size(52.dp),

                tint = Color.Black
            )
        }

        Spacer(Modifier.height(28.dp))

        Text(
            text = "Ваш кошик порожній",

            fontFamily = FontFamily.Serif,

            fontSize = 30.sp,

            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(14.dp))

        Text(
            text = "Додайте трохи краси у свій день. " +
                    "Оберіть квіти, які подарують емоції.",

            fontSize = 15.sp,

            lineHeight = 23.sp,

            textAlign = TextAlign.Center,

            color = Color.Gray
        )

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = onContinueShopping,

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF171717),

                contentColor = Color.White
            )
        ) {

            Text("Перейти до каталогу")

            Spacer(Modifier.width(12.dp))

            Icon(
                imageVector = Icons.Outlined.ArrowForward,

                contentDescription = null
            )
        }
    }
}