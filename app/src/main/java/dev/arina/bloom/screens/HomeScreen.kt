package dev.arina.bloom.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.arina.bloom.components.BouquetCard
import dev.arina.bloom.components.CategoryItem
import dev.arina.bloom.components.HeroBanner
import dev.arina.bloom.data.BouquetData
import kotlinx.coroutines.launch
import dev.arina.bloom.model.Bouquet

private data class FlowerCategory(
    val title: String,
    val icon: ImageVector
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    favoriteIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    onProductClick: (Bouquet) -> Unit
) {

    val categories = listOf(
        FlowerCategory(
            "Букети",
            Icons.Outlined.LocalFlorist
        ),
        FlowerCategory(
            "Рослини",
            Icons.Outlined.Yard
        ),
        FlowerCategory(
            "Композиції",
            Icons.Outlined.Spa
        ),
        FlowerCategory(
            "Подарунки",
            Icons.Outlined.CardGiftcard
        )
    )

    var selectedCategory by rememberSaveable {
        mutableIntStateOf(0)
    }

    var showAll by rememberSaveable {
        mutableStateOf(false)
    }

    val filteredBouquets = remember(
        selectedCategory,
        showAll
    ) {

        val products = BouquetData.getByCategory(
            selectedCategory
        )

        if (showAll) {
            products
        } else {
            products.filter { it.isPopular }
        }
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        state = listState,
        contentPadding = PaddingValues(
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        // Рекламний банер

        item {

            Box(
                modifier = Modifier.padding(
                    horizontal = 16.dp
                )
            ) {

                HeroBanner(
                    onShopClick = {

                        selectedCategory = 0
                        showAll = true

                        scope.launch {
                            listState.animateScrollToItem(2)
                        }
                    }
                )
            }
        }

        // Категорії

        item {

            LazyRow(
                contentPadding = PaddingValues(
                    horizontal = 16.dp
                ),
                horizontalArrangement =
                    Arrangement.spacedBy(10.dp)
            ) {

                itemsIndexed(categories) { index, category ->

                    CategoryItem(
                        title = category.title,
                        icon = category.icon,
                        selected = selectedCategory == index,
                        onClick = {

                            selectedCategory = index
                            showAll = false
                        }
                    )
                }
            }
        }

        // Заголовок каталогу

        item {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(
                    text = when (selectedCategory) {

                        0 -> if (showAll)
                            "Усі букети"
                        else
                            "Популярні букети"

                        1 -> "Кімнатні рослини"

                        2 -> "Композиції"

                        else -> "Подарунки"
                    },

                    fontFamily = FontFamily.Serif,
                    fontSize = 24.sp,
                    lineHeight = 28.sp,

                    modifier = Modifier.weight(1f)
                )

                TextButton(
                    onClick = {
                        showAll = !showAll
                    }
                ) {

                    Text(
                        text = if (showAll)
                            "Згорнути"
                        else
                            "Дивитися все →",

                        fontSize = 12.sp
                    )
                }
            }
        }

        // Каталог у дві колонки

        items(
            count = (filteredBouquets.size + 1) / 2
        ) { rowIndex ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                val firstIndex = rowIndex * 2
                val secondIndex = firstIndex + 1

                val firstBouquet =
                    filteredBouquets[firstIndex]

                BouquetCard(
                    bouquet = firstBouquet,

                    isFavorite = favoriteIds.contains(
                        firstBouquet.id
                    ),

                    onFavoriteClick = {
                        onFavoriteClick(firstBouquet.id)
                    },

                    onClick = {
                        onProductClick(firstBouquet)
                    },

                    modifier = Modifier.weight(1f)
                )

                if (secondIndex < filteredBouquets.size) {

                    val secondBouquet =
                        filteredBouquets[secondIndex]

                    BouquetCard(
                        bouquet = secondBouquet,

                        isFavorite = favoriteIds.contains(
                            secondBouquet.id
                        ),

                        onFavoriteClick = {
                            onFavoriteClick(secondBouquet.id)
                        },

                        onClick = {
                            onProductClick(secondBouquet)
                        },

                        modifier = Modifier.weight(1f)
                    )

                } else {

                    Spacer(
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Нижня частина сторінки

        item {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally,

                verticalArrangement =
                    Arrangement.spacedBy(10.dp)
            ) {

                HorizontalDivider()

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "Bloom.",
                    fontFamily = FontFamily.Serif,
                    fontSize = 32.sp
                )

                Text(
                    text = "Квіти для ваших особливих моментів",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme
                        .onSurfaceVariant
                )

                Text(
                    text = "З любов'ю до деталей ♡",
                    fontSize = 12.sp
                )
            }
        }
    }
}