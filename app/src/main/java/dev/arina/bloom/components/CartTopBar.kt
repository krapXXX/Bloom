package dev.arina.bloom.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartTopBar(
    onBackClick: () -> Unit
) {
    CenterAlignedTopAppBar(

        title = {
            Text(
                text = "Bloom.",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp
            )
        },

        navigationIcon = {
            IconButton(
                onClick = onBackClick
            ) {
                Icon(
                    imageVector =
                        Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Назад"
                )
            }
        },

        colors = TopAppBarDefaults
            .centerAlignedTopAppBarColors(
                containerColor =
                    MaterialTheme.colorScheme.background
            ),

        windowInsets = WindowInsets(0, 0, 0, 0)
    )
}