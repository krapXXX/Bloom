package dev.arina.bloom.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CheckoutDialog(
    totalPrice: Int,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {

    var name by rememberSaveable {
        mutableStateOf("")
    }

    var phone by rememberSaveable {
        mutableStateOf("")
    }

    var address by rememberSaveable {
        mutableStateOf("")
    }

    val phoneDigits = phone.filter { it.isDigit() }

    val isValid =
        name.trim().length >= 2 &&
                (
                        (phoneDigits.length == 10 &&
                                phoneDigits.startsWith("0")) ||
                                (phoneDigits.length == 12 &&
                                        phoneDigits.startsWith("380"))
                        ) &&
                address.trim().length >= 5

    AlertDialog(

        onDismissRequest = onDismiss,

        containerColor = Color.White,

        shape = RoundedCornerShape(24.dp),

        title = {

            Text(
                text = "Оформлення\nзамовлення",
                fontFamily = FontFamily.Serif,
                fontSize = 28.sp,
                lineHeight = 32.sp,
                color = Color.Black
            )
        },

        text = {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),

                verticalArrangement =
                    Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Заповніть контактні дані",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                OutlinedTextField(
                    value = name,

                    onValueChange = {
                        name = it
                    },

                    label = {
                        Text("Ваше ім'я")
                    },

                    singleLine = true,

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = phone,

                    onValueChange = {
                        phone = it
                    },

                    label = {
                        Text("Номер телефону")
                    },

                    placeholder = {
                        Text("+380")
                    },

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    ),

                    singleLine = true,

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = address,

                    onValueChange = {
                        address = it
                    },

                    label = {
                        Text("Адреса доставки")
                    },

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()
                )

                HorizontalDivider()

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "До сплати",
                        fontSize = 16.sp,
                        color = Color.Black
                    )

                    Text(
                        text = "$totalPrice ₴",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Text(
                    text = "Оплата при отриманні",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        },

        confirmButton = {

            Button(
                onClick = onConfirm,

                enabled = isValid,

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF171717),
                    contentColor = Color.White
                )
            ) {

                Text("Підтвердити")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {

                Text(
                    text = "Скасувати",
                    color = Color.Gray
                )
            }
        }
    )
}

@Composable
fun OrderSuccessDialog(
    totalPrice: Int,
    onContinueShopping: () -> Unit
) {

    AlertDialog(

        onDismissRequest = onContinueShopping,

        containerColor = Color.White,

        shape = RoundedCornerShape(24.dp),

        icon = {

            Icon(
                imageVector = Icons.Outlined.CheckCircle,

                contentDescription = "Успішно",

                modifier = Modifier.size(64.dp),

                tint = Color.Black
            )
        },

        title = {

            Text(
                text = "Дякуємо за замовлення!",
                fontFamily = FontFamily.Serif,
                fontSize = 28.sp,
                lineHeight = 32.sp,
                color = Color.Black
            )
        },

        text = {

            Column(
                verticalArrangement =
                    Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Ваше замовлення успішно оформлено.",
                    color = Color.Gray
                )

                HorizontalDivider()

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text("Загальна сума")

                    Text(
                        text = "$totalPrice ₴",
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "З любов'ю до деталей ♡",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        },

        confirmButton = {

            Button(
                onClick = onContinueShopping,

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF171717),
                    contentColor = Color.White
                )
            ) {

                Text("Повернутися до каталогу")
            }
        }
    )
}