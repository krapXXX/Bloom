package dev.arina.bloom.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

@Composable
fun ProductGallery(
    images: List<String>,
    productName: String
) {

    if (images.isEmpty()) return

    val pagerState = rememberPagerState(
        pageCount = { images.size }
    )

    val scope = rememberCoroutineScope()

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(330.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFF1F1F1))
        ) {

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->

                AsyncImage(
                    model = images[page],
                    contentDescription = productName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp),

                shape = RoundedCornerShape(50),

                color = Color.White.copy(alpha = 0.9f)
            ) {

                Text(
                    text = "${pagerState.currentPage + 1} / ${images.size}",

                    fontSize = 12.sp,

                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 7.dp
                    )
                )
            }
        }

        LazyRow(
            horizontalArrangement =
                Arrangement.spacedBy(10.dp)
        ) {

            itemsIndexed(images) { index, image ->

                val borderColor by animateColorAsState(
                    targetValue =
                        if (pagerState.currentPage == index)
                            Color(0xFF171717)
                        else
                            Color.Transparent,

                    label = "GalleryBorder"
                )

                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFFF1F1F1))
                        .border(
                            width = 2.dp,
                            color = borderColor,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable {

                            scope.launch {
                                pagerState.animateScrollToPage(
                                    index
                                )
                            }
                        }
                        .padding(3.dp)
                ) {

                    AsyncImage(
                        model = image,
                        contentDescription =
                            "Фотографія ${index + 1}",

                        contentScale = ContentScale.Crop,

                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(11.dp))
                    )
                }
            }
        }
    }
}