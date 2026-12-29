package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.R
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

// One picture in the Featured slider
// programmeId = which programme opens when "View Programme" is tapped
data class FeaturedSlide(
    val imageRes: Int,
    val title: String,
    val subtitle: String,
    val programmeId: Int
)

@Composable
fun HomeScreen(
    viewModel: ProgrammeViewModel,
    onProgrammeClick: (Int) -> Unit,
    onExploreClick: () -> Unit,
    onAddClick: () -> Unit,
    onAchievementsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    // Only programmes that still need money are recommended
    val programmes = viewModel.getActiveProgrammes()

    // The 3 main posters for the slider
    val featuredSlides = listOf(
        FeaturedSlide(
            R.drawable.poster_utama_kids,
            "A Small Donation, A Big Smile",
            "Help children and families in our community.",
            5
        ),
        FeaturedSlide(
            R.drawable.poster_utama_clothes,
            "Share the Warmth",
            "Give everyday clothes to families in need.",
            3
        ),
        FeaturedSlide(
            R.drawable.poster_utama_conflict,
            "Rebuild Hope",
            "Support families affected by conflict.",
            9
        )
    )

    // Remembers which slide is showing
    val pagerState = rememberPagerState(pageCount = { featuredSlides.size })

    // AUTO SLIDE: every 4 seconds move to the next poster.
    // After the last poster it goes back to the first one (that is what % does).
    LaunchedEffect(pagerState) {
        while (true) {
            delay(4000) //4s

            // Do not move it while the user's finger is swiping the slider
            if (!pagerState.isScrollInProgress) {
                val nextPage = (pagerState.currentPage + 1) % featuredSlides.size
                try {
                    pagerState.animateScrollToPage(nextPage)
                } catch (e: CancellationException) {
                    // The user started swiping in the middle of the animation.
                    // If we left the Home page, the loop stops here; otherwise keep sliding.
                    if (!isActive) throw e
                }
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            KindFundBottomBar(
                selected = "Home",
                isAdmin = viewModel.isAdmin,
                onHomeClick = {},
                onExploreClick = onExploreClick,
                onAddClick = onAddClick,
                onAchievementsClick = onAchievementsClick,
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(top = 16.dp, bottom = 12.dp)
        ) {

            // APP HEADER
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "♥ KindFund",
                        style = MaterialTheme.typography.headlineSmall,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "COMMUNITY CARE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        letterSpacing = 2.sp
                    )
                }
            }

            // FEATURED PROGRAMMES
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 20.dp,
                        end = 20.dp,
                        top = 24.dp,
                        bottom = 14.dp
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Featured Programmes",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // See all -> opens the Explore page showing every category
                Text(
                    text = "See all →",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable {
                        viewModel.selectCategory("All")
                        onExploreClick()
                    }
                )
            }

            // IMAGE SLIDER (user can also swipe it with a finger)
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentPadding = PaddingValues(horizontal = 20.dp),
                pageSpacing = 12.dp
            ) { page ->
                val slide = featuredSlides[page]

                FeaturedSlideCard(
                    slide = slide,
                    onClick = { onProgrammeClick(slide.programmeId) }
                )
            }

            // DOTS under the slider (the big terracotta dot = current slide)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(featuredSlides.size) { index ->
                    val isCurrent = pagerState.currentPage == index

                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (isCurrent) 9.dp else 7.dp)
                            .clip(CircleShape)
                            .background(if (isCurrent) KindTerracotta else Color(0xFFE8CFC6))
                    )
                }
            }

            // RECOMMENDED FOR YOU
            Text(
                text = "Recommended for You",
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 26.dp,
                    bottom = 2.dp
                )
            )

            Text(
                text = "Programmes that still need your support.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            if (programmes.isEmpty()) {
                Text(
                    text = "No programmes found.",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(20.dp)
                )
            } else {
                programmes.forEach { programme ->
                    ProgrammeCard(
                        programme = programme,
                        viewModel = viewModel,
                        onViewClick = {
                            onProgrammeClick(programme.id)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ONE SLIDE: poster picture + title + terracotta button on the left side
@Composable
fun FeaturedSlideCard(
    slide: FeaturedSlide,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(slide.imageRes),
                contentDescription = slide.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Words sit on the left side of the poster
            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .fillMaxWidth(0.6f)
                    .padding(16.dp)
            ) {
                Text(
                    text = slide.title,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 22.sp
                )

                Text(
                    text = slide.subtitle,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )

                Button(
                    onClick = onClick,
                    modifier = Modifier.padding(top = 10.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = KindTerracotta,
                        contentColor = MaterialTheme.colorScheme.onPrimary

                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "View Programme →",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// HOME PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Home Screen"
)
@Composable
fun HomePreview() {
    val viewModel = ProgrammeViewModel()
    viewModel.login("admin1", viewModel.demoPassword)

    A216554_Rimaniza_Project1Theme {
        HomeScreen(
            viewModel = viewModel,
            onProgrammeClick = {},
            onExploreClick = {},
            onAddClick = {},
            onAchievementsClick = {},
            onProfileClick = {}
        )
    }
}
