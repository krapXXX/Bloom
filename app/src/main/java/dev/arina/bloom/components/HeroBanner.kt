package dev.arina.bloom.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class BannerSlide(
    val title: String,
    val description: String,
    val imageUrl: String
)

@Composable
fun HeroBanner(
    onShopClick: () -> Unit
) {
    val slides = listOf(
        BannerSlide(
            "Квіти, що\nговорять\nза вас",
            "Букети на будь-яку\nподію з доставкою",
            "https://images.unsplash.com/photo-1490750967868-88aa4486c946?w=1000&q=85"
        ),
        BannerSlide(
            "Краса\nу кожній\nдеталі",
            "Особливі композиції\nдля особливих людей",
            "https://images.unsplash.com/photo-1561181286-d3fee7d55364?w=1000&q=85"
        ),
        BannerSlide(
            "Даруйте\nемоції",
            "Зробіть цей день\nнезабутнім",
            "https://images.unsplash.com/photo-1457089328109-e5d9bd499191?w=1000&q=85"
        )
    )

    val pagerState = rememberPagerState(
        pageCount = { slides.size }
    )

    val scope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        delay(5000)

        if (!pagerState.isScrollInProgress) {
            pagerState.animateScrollToPage(
                (pagerState.currentPage + 1) % slides.size
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(340.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->

            val slide = slides[page]

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE8E8E8))
            ) {
                AsyncImage(
                    model = slide.imageUrl,
                    contentDescription = "Квіти",
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.colorMatrix(
                        ColorMatrix().apply {
                            setToSaturation(0.8f)
                        }
                    ),
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.65f)
                        .align(Alignment.CenterEnd)
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colorStops = arrayOf(
                                    0f to Color(0xFFF1F1F1),
                                    0.35f to Color(0xFFF1F1F1),
                                    0.65f to Color(0x55F1F1F1),
                                    1f to Color.Transparent
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    Text(
                        text = slide.title,
                        fontFamily = FontFamily.Serif,
                        fontSize = 36.sp,
                        lineHeight = 39.sp,
                        color = Color(0xFF171717)
                    )

                    Text(
                        text = slide.description,
                        fontSize = 15.sp,
                        lineHeight = 21.sp,
                        color = Color(0xFF444444)
                    )

                    Button(
                        onClick = onShopClick,
                        shape = CircleShape,
                        contentPadding = PaddingValues(
                            horizontal = 20.dp,
                            vertical = 12.dp
                        )
                    ) {
                        Text("Обрати букет")

                        Spacer(Modifier.width(10.dp))

                        Icon(
                            Icons.AutoMirrored.Outlined.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(slides.size) { index ->

                val width by animateDpAsState(
                    targetValue =
                        if (pagerState.currentPage == index)
                            24.dp
                        else
                            7.dp,
                    label = "IndicatorWidth"
                )

                Box(
                    modifier = Modifier
                        .width(width)
                        .height(7.dp)
                        .clip(CircleShape)
                        .background(
                            if (pagerState.currentPage == index)
                                Color.Black
                            else
                                Color.Gray.copy(alpha = 0.4f)
                        )
                        .clickable {
                            scope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        }
                )
            }
        }
    }
}