package com.example.travelgo

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.travelgo.ui.theme.TravelGoTheme


// --- INI YANG TADI KETINGGALAN ---
val BluePrimary = Color(0xFF1A65E6)

data class OnboardingPage(
    val imageRes: Int,
    val title: String,
    val description: String
)
// ---------------------------------

@Composable
fun GetStartedScreen(onNavigateToLogin: () -> Unit) { // <-- Jangan lupa parameter ini
    val pages = listOf(
        OnboardingPage(
            imageRes = R.drawable.bg_get_started_1,
            title = "Travel\nThe World",
            description = "Temukan destinasi terbaik\ndan buat perjalananmu\nmenjadi berkesan"
        ),
        OnboardingPage(
            imageRes = R.drawable.bg_get_started_2,
            title = "Eksplorasi\nKeindahan Alam",
            description = "Nikmati pemandangan indah\ndan udara segar di berbagai\npenjuru dunia"
        ),
        OnboardingPage(
            imageRes = R.drawable.bg_get_started_3,
            title = "Ciptakan\nMomen Indah",
            description = "Abadikan setiap detik\npetualanganmu bersama\norang tersayang"
        )
    )

    val pagerState = rememberPagerState(pageCount = { pages.size })

    Box(modifier = Modifier.fillMaxSize()) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { position ->
            val pageContent = pages[position]

            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = pageContent.imageRes),
                    contentDescription = "Background $position",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.8f)
                                ),
                                startY = 500f
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = pageContent.title,
                        color = Color.White,
                        fontSize = 40.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 48.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = pageContent.description,
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 16.sp,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(140.dp))
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = BluePrimary,
            modifier = Modifier
                .padding(24.dp)
                .padding(top = 40.dp)
                .size(48.dp)
                .align(Alignment.TopStart)
        ) {
            Icon(
                imageVector = Icons.Default.Explore,
                contentDescription = "Logo Kompas",
                tint = Color.White,
                modifier = Modifier.padding(12.dp)
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
        ) {
            Button(
                onClick = onNavigateToLogin, // <-- Perintah untuk pindah ke Login
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                Text(text = "Mulai Jelajahi", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(pages.size) { iteration ->
                    val isActive = pagerState.currentPage == iteration
                    DotIndicator(isActive = isActive)
                    if (iteration < pages.size - 1) {
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun DotIndicator(isActive: Boolean) {
    val size = if (isActive) 10.dp else 8.dp
    val color = if (isActive) Color.White else Color.White.copy(alpha = 0.4f)

    Box(
        modifier = Modifier
            .size(size)
            .background(color, shape = CircleShape)
    )
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GetStartedScreenPreview() {
    TravelGoTheme {
        GetStartedScreen(onNavigateToLogin = {})
    }
}