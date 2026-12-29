package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

// ACHIEVEMENT PAGE
@Composable
fun AchievementsScreen(
    viewModel: ProgrammeViewModel,
    onProgrammeClick: (Int) -> Unit,
    onHomeClick: () -> Unit,
    onExploreClick: () -> Unit,
    onAddClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    val completed = viewModel.getCompletedProgrammes()

    Scaffold(
        containerColor = KindCream,
        bottomBar = {
            KindFundBottomBar(
                selected = "Achievement",
                isAdmin = viewModel.isAdmin,
                onHomeClick = onHomeClick,
                onExploreClick = onExploreClick,
                onAddClick = onAddClick,
                onAchievementsClick = {},
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = "Our Achievements",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = KindDarkBrown,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp)
            )

            Text(
                text = "Celebrating the difference our community has made together.",
                fontSize = 13.sp,
                color = KindMutedBrown,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
            )

            // TWO SMALL SUMMARY BOXES
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    value = "${completed.size}",
                    label = "Completed programmes",
                    modifier = Modifier.weight(1f)
                )

                StatCard(
                    value = "RM ${viewModel.getTotalCompletedFunds()}",
                    label = "Raised by completed programmes",
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = "Completed Programmes",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = KindDarkBrown,
                modifier = Modifier.padding(start = 20.dp, top = 14.dp, bottom = 4.dp)
            )

            if (completed.isEmpty()) {
                Text(
                    text = "Completed programmes will appear here once they reach their fundraising goal.",
                    fontSize = 13.sp,
                    color = KindMutedBrown,
                    modifier = Modifier.padding(20.dp)
                )
            } else {
                completed.forEach { programme ->
                    ProgrammeCard(
                        programme = programme,
                        viewModel = viewModel,
                        onViewClick = { onProgrammeClick(programme.id) }
                    )
                }
            }
        }
    }
}

// Small box with a big number and a label
@Composable
fun StatCard(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFE9DF)
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = value,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = KindTerracotta
            )

            Text(
                text = label,
                fontSize = 11.sp,
                lineHeight = 15.sp,
                color = Color(0xFF4D403B)
            )
        }
    }
}

// ACHIEVEMENTS PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true, name = "Achievements Screen")
@Composable
fun AchievementsPreview() {
    A216554_Rimaniza_Project1Theme {
        AchievementsScreen(
            viewModel = ProgrammeViewModel(),
            onProgrammeClick = {},
            onHomeClick = {},
            onExploreClick = {},
            onAddClick = {},
            onProfileClick = {}
        )
    }
}
