package dev.arina.bloom.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalFlorist
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.arina.bloom.components.ExpandableInfo
import dev.arina.bloom.components.ProductGallery
import dev.arina.bloom.components.QuantitySelector
import dev.arina.bloom.model.Bouquet

@Composable
fun ProductScreen(
    bouquet: Bouquet,
    onAddToCart: (Bouquet, Int) -> Unit,
    modifier: Modifier = Modifier
) {

    var quantity by rememberSaveable(bouquet.id) {
        mutableIntStateOf(1)
    }

    val totalPrice = bouquet.price * quantity

    val images = remember(bouquet) {

        (listOf(bouquet.imageUrl) + bouquet.gallery)
            .distinct()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),

        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // Галерея фотографій

        ProductGallery(
            images = images,
            productName = bouquet.name
        )

        // Назва та кількість

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement =
                    Arrangement.spacedBy(6.dp)
            ) {

                Text(
                    text = bouquet.name,
                    fontFamily = FontFamily.Serif,
                    fontSize = 34.sp,
                    lineHeight = 38.sp
                )

                AnimatedContent(
                    targetState = totalPrice,
                    label = "PriceAnimation"
                ) { price ->

                    Text(
                        text = "${formatPrice(price)} ₴",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            QuantitySelector(
                quantity = quantity,

                onDecrease = {
                    if (quantity > 1) {
                        quantity--
                    }
                },

                onIncrease = {
                    if (quantity < 99) {
                        quantity++
                    }
                }
            )
        }

        // Опис товару

        Text(
            text = bouquet.description,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            color = Color(0xFF444444)
        )

        if (quantity > 1) {

            Text(
                text = "${formatPrice(bouquet.price)} ₴ за одиницю",
                fontSize = 13.sp,
                color = Color(0xFF777777)
            )
        }

        // Додавання в кошик

        Button(
            onClick = {
                onAddToCart(bouquet, quantity)
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),

            shape = RoundedCornerShape(20.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF171717),
                contentColor = Color.White
            )
        ) {

            Icon(
                imageVector = Icons.Outlined.ShoppingBag,
                contentDescription = null,
                modifier = Modifier.size(23.dp)
            )

            Spacer(Modifier.width(12.dp))

            Text(
                text = "Додати в кошик",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Додаткова інформація

        Column {

            ExpandableInfo(
                icon = Icons.Outlined.LocalShipping,

                title = "Доставка сьогодні",

                subtitle = "По місту від 90 ₴",

                description =
                    "Доставимо ваше замовлення за вказаною " +
                            "адресою у зручний для вас час. " +
                            "Вартість доставки залежить від адреси."
            )

            ExpandableInfo(
                icon = Icons.Outlined.LocalFlorist,

                title = "Гарантія якості",

                subtitle = "З любов'ю до деталей",

                description =
                    "Ми ретельно перевіряємо кожне " +
                            "замовлення перед відправленням. " +
                            "Квіти та рослини потребують " +
                            "регулярного догляду."
            )

            HorizontalDivider(
                color = Color(0xFFE5E5E5)
            )
        }

        Spacer(Modifier.height(12.dp))
    }
}

private fun formatPrice(price: Int): String {

    return String.format(
        java.util.Locale.US,
        "%,d",
        price
    ).replace(",", " ")
}