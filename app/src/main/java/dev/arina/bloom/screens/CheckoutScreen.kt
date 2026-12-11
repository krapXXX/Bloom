package dev.arina.bloom.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.arina.bloom.components.CheckoutOption
import dev.arina.bloom.model.CartItem
import dev.arina.bloom.model.Order

@Composable
fun CheckoutScreen(
    cartItems: List<CartItem>,
    onConfirmOrder: (Order) -> Unit,
    modifier: Modifier = Modifier
) {

    // Контактні дані

    var customerName by rememberSaveable {
        mutableStateOf("")
    }

    var phone by rememberSaveable {
        mutableStateOf("")
    }

    var address by rememberSaveable {
        mutableStateOf("")
    }

    var comment by rememberSaveable {
        mutableStateOf("")
    }

    // Спосіб доставки

    var deliveryMethod by rememberSaveable {
        mutableStateOf("courier")
    }

    // Спосіб оплати

    var paymentMethod by rememberSaveable {
        mutableStateOf("cash")
    }

    var submitted by rememberSaveable {
        mutableStateOf(false)
    }

    // Розрахунок вартості

    val subtotal = cartItems.sumOf {
        it.totalPrice
    }

    val totalQuantity = cartItems.sumOf {
        it.quantity
    }

    val deliveryPrice = if (
        deliveryMethod == "courier"
    ) {
        150
    } else {
        0
    }

    val totalPrice = subtotal + deliveryPrice

    val animatedTotal by animateIntAsState(
        targetValue = totalPrice,
        animationSpec = tween(350),
        label = "checkoutTotal"
    )

    // Валідація

    val nameValid =
        customerName.trim().length >= 2

    val phoneValid =
        phone.filter { it.isDigit() }.let {
            (it.length == 10 && it.startsWith("0")) ||
                    (it.length == 12 && it.startsWith("380"))
        }

    val addressValid =
        deliveryMethod == "pickup" ||
                address.trim().length >= 5

    val formValid =
        nameValid &&
                phoneValid &&
                addressValid &&
                cartItems.isNotEmpty()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 20.dp),

        verticalArrangement =
            Arrangement.spacedBy(18.dp)
    ) {

        Spacer(Modifier.height(8.dp))

        // Заголовок

        Text(
            text = "Оформлення\nзамовлення",
            fontFamily = FontFamily.Serif,
            fontSize = 36.sp,
            lineHeight = 40.sp,
            color = Color.Black
        )

        Text(
            text = "Ще декілька деталей — і квіти " +
                    "вже на шляху до вас.",

            fontSize = 14.sp,
            lineHeight = 21.sp,
            color = Color.Gray
        )

        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        // 01. Контактні дані

        CheckoutSectionTitle(
            number = "01",
            title = "Контактні дані"
        )

        CheckoutTextField(
            value = customerName,

            onValueChange = {
                customerName = it
            },

            label = "Ваше ім'я",

            placeholder = "Введіть ім'я",

            isError = submitted && !nameValid,

            errorMessage = "Введіть ваше ім'я"
        )

        CheckoutTextField(
            value = phone,

            onValueChange = {
                phone = it
            },

            label = "Номер телефону",

            placeholder = "+380",

            keyboardType = KeyboardType.Phone,

            isError = submitted && !phoneValid,

            errorMessage = "Введіть коректний номер телефону"
        )

        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        // 02. Доставка

        CheckoutSectionTitle(
            number = "02",
            title = "Спосіб доставки"
        )

        CheckoutOption(
            title = "Кур'єрська доставка",

            description =
                "Доставимо квіти за вашою адресою",

            icon = Icons.Outlined.LocalShipping,

            price = "150 ₴",

            selected = deliveryMethod == "courier",

            onClick = {
                deliveryMethod = "courier"
            }
        )

        CheckoutOption(
            title = "Самовивіз",

            description =
                "Заберіть замовлення самостійно",

            icon = Icons.Outlined.Storefront,

            price = "Безкоштовно",

            selected = deliveryMethod == "pickup",

            onClick = {
                deliveryMethod = "pickup"
            }
        )

        // Поле адреси з анімацією

        AnimatedVisibility(
            visible = deliveryMethod == "courier",

            enter = expandVertically() + fadeIn(),

            exit = shrinkVertically() + fadeOut()
        ) {

            CheckoutTextField(
                value = address,

                onValueChange = {
                    address = it
                },

                label = "Адреса доставки",

                placeholder =
                    "Вулиця, будинок, квартира",

                isError = submitted && !addressValid,

                errorMessage = "Введіть адресу доставки"
            )
        }

        AnimatedVisibility(
            visible = deliveryMethod == "pickup"
        ) {

            Surface(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp),

                color = Color(0xFFF0F0F0)
            ) {

                Row(
                    modifier = Modifier.padding(16.dp),

                    verticalAlignment =
                        Alignment.CenterVertically,

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    Icon(
                        imageVector =
                            Icons.Outlined.LocationOn,

                        contentDescription = null,

                        tint = Color.Black
                    )

                    Column {

                        Text(
                            text = "Bloom. Flower Studio",

                            fontWeight = FontWeight.Medium,

                            color = Color.Black
                        )

                        Text(
                            text = "Адресу самовивозу уточнимо " +
                                    "після оформлення",

                            fontSize = 12.sp,

                            color = Color.Gray
                        )
                    }
                }
            }
        }

        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        // 03. Оплата

        CheckoutSectionTitle(
            number = "03",
            title = "Спосіб оплати"
        )

        CheckoutOption(
            title = "Готівкою",

            description = "Оплата при отриманні",

            icon = Icons.Outlined.Payments,

            selected = paymentMethod == "cash",

            onClick = {
                paymentMethod = "cash"
            }
        )

        CheckoutOption(
            title = "Банківською карткою",

            description =
                "Оплата карткою при отриманні",

            icon = Icons.Outlined.CreditCard,

            selected = paymentMethod == "card",

            onClick = {
                paymentMethod = "card"
            }
        )

        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        // 04. Побажання

        CheckoutSectionTitle(
            number = "04",
            title = "Ваші побажання"
        )

        CheckoutTextField(
            value = comment,

            onValueChange = {
                comment = it
            },

            label = "Коментар (необов'язково)",

            placeholder =
                "Текст листівки або побажання до замовлення",

            singleLine = false
        )

        HorizontalDivider(
            color = Color(0xFFE0E0E0)
        )

        // Підсумок замовлення

        Text(
            text = "Ваше замовлення",

            fontFamily = FontFamily.Serif,

            fontSize = 28.sp,

            color = Color.Black
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(20.dp),

            color = Color.White
        ) {

            Column(
                modifier = Modifier.padding(20.dp),

                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                cartItems.forEach { item ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "${item.bouquet.name} " +
                                    "× ${item.quantity}",

                            modifier = Modifier.weight(1f),

                            fontSize = 14.sp,

                            color = Color.Black
                        )

                        Text(
                            text = "${item.totalPrice} ₴",

                            fontWeight = FontWeight.Medium,

                            color = Color.Black
                        )
                    }
                }

                HorizontalDivider()

                CheckoutSummaryRow(
                    title = "Товари ($totalQuantity)",
                    value = "$subtotal ₴"
                )

                CheckoutSummaryRow(
                    title = "Доставка",

                    value = if (deliveryPrice == 0)
                        "Безкоштовно"
                    else
                        "$deliveryPrice ₴"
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
                        text = "До сплати",

                        fontSize = 18.sp,

                        fontWeight = FontWeight.Medium,

                        color = Color.Black
                    )

                    Text(
                        text = "$animatedTotal ₴",

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold,

                        color = Color.Black
                    )
                }
            }
        }

        // Повідомлення про помилки

        AnimatedVisibility(
            visible = submitted && !formValid
        ) {

            Text(
                text = "Перевірте контактні дані " +
                        "та адресу доставки.",

                color = MaterialTheme.colorScheme.error,

                fontSize = 13.sp
            )
        }

        // Підтвердження замовлення

        Button(
            onClick = {

                submitted = true

                if (formValid) {

                    val order = Order(
                        customerName =
                            customerName.trim(),

                        phone = phone.trim(),

                        address = if (
                            deliveryMethod == "courier"
                        ) {
                            address.trim()
                        } else {
                            "Самовивіз"
                        },

                        deliveryMethod = deliveryMethod,

                        paymentMethod = paymentMethod,

                        comment = comment.trim(),

                        items = cartItems.toList(),

                        deliveryPrice = deliveryPrice
                    )

                    onConfirmOrder(order)
                }
            },

            enabled = cartItems.isNotEmpty(),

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
                text = "Підтвердити замовлення",

                fontSize = 16.sp
            )

            Spacer(Modifier.width(10.dp))

            Icon(
                imageVector = Icons.Outlined.ArrowForward,

                contentDescription = null
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.Center,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.Lock,

                contentDescription = null,

                modifier = Modifier.size(14.dp),

                tint = Color.Gray
            )

            Spacer(Modifier.width(6.dp))

            Text(
                text = "Оплата при отриманні замовлення",

                fontSize = 12.sp,

                color = Color.Gray
            )
        }

        Spacer(Modifier.height(20.dp))
    }
}
@Composable
private fun CheckoutSectionTitle(
    number: String,
    title: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,

        horizontalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = number,

            fontSize = 14.sp,

            color = Color.Gray
        )

        Text(
            text = title,

            fontFamily = FontFamily.Serif,

            fontSize = 25.sp,

            color = Color.Black
        )
    }
}

@Composable
private fun CheckoutTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    isError: Boolean = false,
    errorMessage: String = ""
) {

    Column(
        verticalArrangement =
            Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = label,

            fontSize = 14.sp,

            fontWeight = FontWeight.Medium,

            color = Color.Black
        )

        OutlinedTextField(
            value = value,

            onValueChange = onValueChange,

            modifier = Modifier.fillMaxWidth(),

            placeholder = {

                Text(
                    text = placeholder,

                    fontSize = 14.sp,

                    color = Color.Gray
                )
            },

            singleLine = singleLine,

            minLines = if (singleLine) 1 else 3,

            maxLines = if (singleLine) 1 else 5,

            isError = isError,

            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),

            shape = RoundedCornerShape(14.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,

                unfocusedBorderColor =
                    Color(0xFFDADADA),

                focusedContainerColor = Color.White,

                unfocusedContainerColor = Color.White,

                focusedTextColor = Color.Black,

                unfocusedTextColor = Color.Black,

                cursorColor = Color.Black
            )
        )

        if (isError) {

            Text(
                text = errorMessage,

                color = MaterialTheme.colorScheme.error,

                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun CheckoutSummaryRow(
    title: String,
    value: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = title,

            color = Color.Gray,

            fontSize = 14.sp
        )

        Text(
            text = value,

            color = Color.Black,

            fontWeight = FontWeight.Medium,

            fontSize = 14.sp
        )
    }
}