package dev.arina.bloom.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.arina.bloom.model.Order

@Composable
fun OrderSuccessScreen(
    order: Order,
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier
) {

    val scale = remember {
        Animatable(0f)
    }

    LaunchedEffect(Unit) {

        scale.animateTo(
            targetValue = 1f,

            animationSpec = spring(
                dampingRatio =
                    Spring.DampingRatioMediumBouncy,

                stiffness =
                    Spring.StiffnessLow
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(36.dp))

        // Анімована іконка

        Box(
            modifier = Modifier
                .scale(scale.value)
                .size(110.dp)
                .background(
                    color = Color(0xFFEDEDED),

                    shape = RoundedCornerShape(50)
                ),

            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Outlined.Check,

                contentDescription = "Успішно",

                modifier = Modifier.size(58.dp),

                tint = Color.Black
            )
        }

        Spacer(Modifier.height(30.dp))

        Text(
            text = "Дякуємо за\nзамовлення!",

            fontFamily = FontFamily.Serif,

            fontSize = 36.sp,

            lineHeight = 40.sp,

            textAlign = TextAlign.Center,

            color = Color.Black
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "${order.customerName}, ваші квіти " +
                    "вже на крок ближче до особливого моменту.",

            fontSize = 15.sp,

            lineHeight = 23.sp,

            color = Color.Gray,

            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(30.dp))

        // Інформація про замовлення

        Surface(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(20.dp),

            color = Color.White,

            shadowElevation = 2.dp
        ) {

            Column(
                modifier = Modifier.padding(20.dp),

                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                OrderInfoRow(
                    title = "Номер замовлення",

                    value = "#${order.id}"
                )

                HorizontalDivider()

                OrderInfoRow(
                    title = "Кількість товарів",

                    value = "${order.totalQuantity} шт."
                )

                OrderInfoRow(
                    title = "Доставка",

                    value = if (
                        order.deliveryMethod == "courier"
                    ) {
                        "Кур'єрська"
                    } else {
                        "Самовивіз"
                    }
                )

                OrderInfoRow(
                    title = "Оплата",

                    value = if (
                        order.paymentMethod == "cash"
                    ) {
                        "Готівкою"
                    } else {
                        "Карткою"
                    }
                )

                HorizontalDivider()

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Text(
                        text = "Загальна сума",

                        fontSize = 16.sp,

                        fontWeight = FontWeight.Medium,

                        color = Color.Black
                    )

                    Text(
                        text = "${order.totalPrice} ₴",

                        fontSize = 25.sp,

                        fontWeight = FontWeight.Bold,

                        color = Color.Black
                    )
                }
            }
        }

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = onContinueShopping,

            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF171717),

                contentColor = Color.White
            )
        ) {

            Text(
                text = "Повернутися до каталогу",

                fontSize = 15.sp
            )

            Spacer(Modifier.width(10.dp))

            Icon(
                imageVector = Icons.Outlined.ArrowForward,

                contentDescription = null
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "З любов'ю до деталей ♡",

            fontSize = 13.sp,

            color = Color.Gray
        )

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun OrderInfoRow(
    title: String,
    value: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =
            Arrangement.SpaceBetween,

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Text(
            text = title,

            fontSize = 13.sp,

            color = Color.Gray
        )

        Text(
            text = value,

            fontSize = 14.sp,

            fontWeight = FontWeight.Medium,

            color = Color.Black
        )
    }
}