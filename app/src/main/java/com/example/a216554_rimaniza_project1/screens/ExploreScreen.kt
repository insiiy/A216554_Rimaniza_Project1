package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.ui.icons.KindFundIcons
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

private val ExploreCream = Color(0xFFFFF8F6)
private val ExploreTerracotta = Color(0xFFC96F55)
private val ExploreDarkBrown = Color(0xFF231917)
private val ExploreMutedBrown = Color(0xFF53433F)
private val ExploreSoftPeach = Color(0xFFFFDBD2)
private val ExploreLightPeach = Color(0xFFF5DDD8)

@Composable
fun ExploreScreen(
    viewModel: ProgrammeViewModel,
    onProgrammeClick: (Int) -> Unit,
    onHomeClick: () -> Unit,
    onAddClick: () -> Unit,
    onAchievementsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    // emoji, label shown in the box, real category name
    val categories = listOf(
        Triple("✨", "All", "All"),
        Triple("🍚", "Food Aid", "Food Aid"),
        Triple("👕", "Clothing", "Clothing"),
        Triple("🤝", "Community", "Community"),
        Triple("🌏", "Climate", "Climate Change"),
        Triple("🕊️", "Conflict", "Conflict")
    )

    // Programmes that match the search text + chosen category
    val programmes = viewModel.getFilteredProgrammes()

    Scaffold(
        containerColor = ExploreCream,
        bottomBar = {
            KindFundBottomBar(
                selected = "Explore",
                isAdmin = viewModel.isAdmin,
                onHomeClick = onHomeClick,
                onExploreClick = {},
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
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // PAGE HEADER
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "⌖",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    color = ExploreTerracotta
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Explore Programmes",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = ExploreTerracotta
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Find a cause you would like to support.",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = ExploreMutedBrown,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            // SEARCH BAR WITH ORANGE OUTLINE
            // Every letter typed is sent to the ViewModel, and the list below filters itself.
            OutlinedTextField(
                value = viewModel.searchText,
                onValueChange = { viewModel.updateSearch(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(top = 16.dp),
                placeholder = {
                    Text(
                        text = "Search for programmes...",
                        fontSize = 14.sp,
                        color = ExploreMutedBrown
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = KindFundIcons.Search,
                        contentDescription = "Search",
                        tint = ExploreTerracotta
                    )
                },
                trailingIcon = {
                    // Small "✕" to clear the search quickly
                    if (viewModel.searchText.isNotEmpty()) {
                        TextButton(onClick = { viewModel.updateSearch("") }) {
                            Text("✕", color = ExploreMutedBrown)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ExploreTerracotta,
                    unfocusedBorderColor = ExploreTerracotta,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    cursorColor = ExploreTerracotta,
                    focusedTextColor = ExploreDarkBrown,
                    unfocusedTextColor = ExploreDarkBrown
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            // CATEGORY BOXES
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                categories.forEach { item ->
                    ExploreCategoryItem(
                        emoji = item.first,
                        name = item.second,
                        selected = viewModel.selectedCategory == item.third,
                        onClick = {
                            viewModel.selectCategory(item.third)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // AVAILABLE PROGRAMMES
            Text(
                text = "Available Programmes (${programmes.size})",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = ExploreDarkBrown,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Browse available community support programmes.",
                fontSize = 13.sp,
                color = ExploreMutedBrown,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (programmes.isEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(top = 12.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFF8F2)
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )
                ) {
                    Text(
                        text = "No programmes found. Try another search or category.",
                        fontSize = 14.sp,
                        color = ExploreMutedBrown,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            } else {
                // Same card as Home, with donation progress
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

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

// CATEGORY BOX
@Composable
fun ExploreCategoryItem(
    emoji: String,
    name: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(100.dp)
            .height(84.dp)
            .shadow(
                elevation = if (selected) 4.dp else 2.dp,
                shape = RoundedCornerShape(18.dp)
            )
            .clip(RoundedCornerShape(18.dp))
            .background(
                if (selected) ExploreSoftPeach
                else ExploreLightPeach
            )
            .clickable {
                onClick()
            }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = emoji,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = name,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            color = if (selected) ExploreTerracotta else ExploreDarkBrown,
            maxLines = 1
        )
    }
}

// EXPLORE PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Explore Screen"
)
@Composable
fun ExplorePreview() {
    val viewModel = ProgrammeViewModel()

    A216554_Rimaniza_Project1Theme {
        ExploreScreen(
            viewModel = viewModel,
            onProgrammeClick = {},
            onHomeClick = {},
            onAddClick = {},
            onAchievementsClick = {},
            onProfileClick = {}
        )
    }
}
