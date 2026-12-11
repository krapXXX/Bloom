package dev.arina.bloom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import dev.arina.bloom.components.BloomTopBar
import dev.arina.bloom.components.ProductTopBar
import dev.arina.bloom.components.CartTopBar
import dev.arina.bloom.components.CheckoutDialog
import dev.arina.bloom.components.OrderSuccessDialog

import dev.arina.bloom.model.Bouquet
import dev.arina.bloom.model.CartItem
import dev.arina.bloom.data.BouquetData

import dev.arina.bloom.screens.HomeScreen
import dev.arina.bloom.screens.ProductScreen
import dev.arina.bloom.screens.CartScreen

import dev.arina.bloom.ui.theme.BloomTheme
import androidx.compose.ui.unit.dp

import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge(

            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),

            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )

        setContent {

            BloomTheme {

                BloomApp()
            }
        }
    }
}


@Composable
fun BloomApp() {

    // ==============================
    // Навігація
    // ==============================

    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        backStackEntry?.destination?.route

    val currentProductId =
        backStackEntry?.arguments?.getInt("id")

    val currentProduct =
        currentProductId?.let {
            BouquetData.getById(it)
        }


    // ==============================
    // Обране
    // ==============================

    var favoriteIds by rememberSaveable {
        mutableStateOf(arrayListOf<Int>())
    }


    // ==============================
    // Кошик
    // ==============================

    val cartItems = remember {
        mutableStateListOf<CartItem>()
    }

    val cartCount = cartItems.sumOf {
        it.quantity
    }

    val cartTotal = cartItems.sumOf {
        it.totalPrice
    }


    // ==============================
    // Оформлення замовлення
    // ==============================

    var showCheckoutDialog by rememberSaveable {
        mutableStateOf(false)
    }

    var showSuccessDialog by rememberSaveable {
        mutableStateOf(false)
    }

    var completedOrderTotal by rememberSaveable {
        mutableIntStateOf(0)
    }


    // ==============================
    // Snackbar
    // ==============================

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()


    // ==============================
    // Додавання в обране
    // ==============================

    fun toggleFavorite(bouquetId: Int) {

        favoriteIds = if (
            favoriteIds.contains(bouquetId)
        ) {

            ArrayList(
                favoriteIds.filter {
                    it != bouquetId
                }
            )

        } else {

            ArrayList(
                favoriteIds + bouquetId
            )
        }
    }


    // ==============================
    // Додавання товару в кошик
    // ==============================

    fun addToCart(
        bouquet: Bouquet,
        quantity: Int
    ) {

        if (quantity <= 0) return

        val existingIndex = cartItems.indexOfFirst {
            it.bouquet.id == bouquet.id
        }

        if (existingIndex >= 0) {

            val existingItem =
                cartItems[existingIndex]

            cartItems[existingIndex] =
                existingItem.copy(
                    quantity =
                        existingItem.quantity + quantity
                )

        } else {

            cartItems.add(
                CartItem(
                    bouquet = bouquet,
                    quantity = quantity
                )
            )
        }

        scope.launch {

            snackbarHostState.currentSnackbarData
                ?.dismiss()

            snackbarHostState.showSnackbar(

                message =
                    "${bouquet.name} додано в кошик",

                duration = SnackbarDuration.Short
            )
        }
    }


    // ==============================
    // Збільшення кількості товару
    // ==============================

    fun increaseQuantity(bouquetId: Int) {

        val index = cartItems.indexOfFirst {
            it.bouquet.id == bouquetId
        }

        if (index >= 0) {

            val item = cartItems[index]

            cartItems[index] = item.copy(
                quantity = item.quantity + 1
            )
        }
    }


    // ==============================
    // Зменшення кількості товару
    // ==============================

    fun decreaseQuantity(bouquetId: Int) {

        val index = cartItems.indexOfFirst {
            it.bouquet.id == bouquetId
        }

        if (index >= 0) {

            val item = cartItems[index]

            if (item.quantity > 1) {

                cartItems[index] = item.copy(
                    quantity = item.quantity - 1
                )
            }
        }
    }


    // ==============================
    // Видалення товару
    // ==============================

    fun removeFromCart(bouquetId: Int) {

        val index = cartItems.indexOfFirst {
            it.bouquet.id == bouquetId
        }

        if (index >= 0) {

            val removedItem =
                cartItems.removeAt(index)

            scope.launch {

                snackbarHostState.currentSnackbarData
                    ?.dismiss()

                snackbarHostState.showSnackbar(

                    message =
                        "${removedItem.bouquet.name} видалено",

                    duration = SnackbarDuration.Short
                )
            }
        }
    }


    // ==============================
    // Відкриття кошика
    // ==============================

    fun showCart() {

        navController.navigate("cart") {

            launchSingleTop = true
        }
    }


    // ==============================
    // Повернення до каталогу
    // ==============================

    fun continueShopping() {

        navController.navigate("home") {

            popUpTo("home") {
                inclusive = false
            }

            launchSingleTop = true
        }
    }


    // ==============================
    // Діалог оформлення замовлення
    // ==============================

    if (showCheckoutDialog && cartItems.isNotEmpty()) {

        CheckoutDialog(

            totalPrice = cartTotal,

            onDismiss = {

                showCheckoutDialog = false
            },

            onConfirm = {

                completedOrderTotal = cartTotal

                showCheckoutDialog = false

                cartItems.clear()

                showSuccessDialog = true
            }
        )
    }


    // ==============================
    // Успішне оформлення замовлення
    // ==============================

    if (showSuccessDialog) {

        OrderSuccessDialog(

            totalPrice = completedOrderTotal,

            onContinueShopping = {

                showSuccessDialog = false

                continueShopping()
            }
        )
    }


    // ==============================
    // Основний інтерфейс
    // ==============================

    Scaffold(

        containerColor =
            MaterialTheme.colorScheme.background,

        snackbarHost = {

            SnackbarHost(snackbarHostState)
        },

        topBar = {

            Column(
                modifier = Modifier.statusBarsPadding()
            ) {

                when {

                    // Верхня панель кошика

                    currentRoute == "cart" -> {

                        CartTopBar(

                            onBackClick = {

                                navController.popBackStack()
                            }
                        )
                    }


                    // Верхня панель товару

                    currentRoute == "product/{id}" &&
                            currentProduct != null -> {

                        ProductTopBar(

                            isFavorite = favoriteIds.contains(
                                currentProduct.id
                            ),

                            cartCount = cartCount,

                            onBackClick = {

                                navController.popBackStack()
                            },

                            onFavoriteClick = {

                                toggleFavorite(
                                    currentProduct.id
                                )
                            },

                            onCartClick = {

                                showCart()
                            }
                        )
                    }


                    // Верхня панель головної сторінки

                    else -> {

                        BloomTopBar(

                            cartCount = cartCount,

                            onCartClick = {

                                showCart()
                            }
                        )
                    }
                }
            }
        }

    ) { innerPadding ->


        // ==============================
        // Навігація між екранами
        // ==============================

        NavHost(

            navController = navController,

            startDestination = "home",

            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),


            // Анімація відкриття сторінки

            enterTransition = {

                slideInHorizontally(
                    initialOffsetX = { it / 3 }
                ) + fadeIn()
            },

            exitTransition = {

                slideOutHorizontally(
                    targetOffsetX = { -it / 3 }
                ) + fadeOut()
            },


            // Анімація повернення назад

            popEnterTransition = {

                slideInHorizontally(
                    initialOffsetX = { -it / 3 }
                ) + fadeIn()
            },

            popExitTransition = {

                slideOutHorizontally(
                    targetOffsetX = { it / 3 }
                ) + fadeOut()
            }

        ) {


            // ==============================
            // Головна сторінка
            // ==============================

            composable("home") {

                HomeScreen(

                    favoriteIds = favoriteIds,

                    onFavoriteClick = { bouquetId ->

                        toggleFavorite(bouquetId)
                    },

                    onProductClick = { bouquet ->

                        navController.navigate(
                            "product/${bouquet.id}"
                        ) {

                            launchSingleTop = true
                        }
                    }
                )
            }


            // ==============================
            // Сторінка товару
            // ==============================

            composable(

                route = "product/{id}",

                arguments = listOf(

                    navArgument("id") {

                        type = NavType.IntType
                    }
                )

            ) { entry ->

                val id = entry.arguments
                    ?.getInt("id")

                val bouquet = id?.let {

                    BouquetData.getById(it)
                }

                if (bouquet != null) {

                    ProductScreen(

                        bouquet = bouquet,

                        onAddToCart = {
                                selectedBouquet,
                                quantity ->

                            addToCart(
                                selectedBouquet,
                                quantity
                            )
                        }
                    )

                } else {

                    Column(

                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),

                        verticalArrangement =
                            Arrangement.spacedBy(16.dp)
                    ) {

                        Text("Товар не знайдено")

                        Button(

                            onClick = {

                                continueShopping()
                            }

                        ) {

                            Text("Повернутися")
                        }
                    }
                }
            }


            // ==============================
            // Сторінка кошика
            // ==============================

            composable("cart") {

                CartScreen(

                    cartItems = cartItems,

                    onIncrease = { bouquetId ->

                        increaseQuantity(bouquetId)
                    },

                    onDecrease = { bouquetId ->

                        decreaseQuantity(bouquetId)
                    },

                    onRemove = { bouquetId ->

                        removeFromCart(bouquetId)
                    },

                    onContinueShopping = {

                        continueShopping()
                    },

                    onCheckout = {

                        if (cartItems.isNotEmpty()) {

                            showCheckoutDialog = true
                        }
                    }
                )
            }
        }
    }
}