package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.ui.icons.KindFundIcons
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

// MY PROFILE PAGE
// Greets the person by the USERNAME they logged in with, e.g. "Hello, admin1",
// shows total donations, and links to History, Saved, Achievements and Log Out.
@Composable
fun ProfileScreen(
    viewModel: ProgrammeViewModel,
    onHomeClick: () -> Unit,
    onExploreClick: () -> Unit,
    onAddClick: () -> Unit,
    onAchievementsClick: () -> Unit,
    onDonationHistoryClick: () -> Unit,
    onSavedClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Scaffold(
        containerColor = KindCream,
        bottomBar = {
            KindFundBottomBar(
                selected = "Profile",
                isAdmin = viewModel.isAdmin,
                onHomeClick = onHomeClick,
                onExploreClick = onExploreClick,
                onAddClick = onAddClick,
                onAchievementsClick = onAchievementsClick,
                onProfileClick = {}
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "My Profile",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = KindDarkBrown
            )

            Spacer(modifier = Modifier.height(16.dp))

            // GREETING (Hello Admin / Hello User)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFDBD2)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = KindFundIcons.Person,
                        contentDescription = null,
                        tint = KindTerracotta,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = "Hello, ${viewModel.currentUsername} 👋",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KindDarkBrown
                    )

                    Text(
                        // Full name + account type under the username
                        text = (viewModel.currentUser?.fullName ?: "") +
                                if (viewModel.isAdmin) " · Admin (can add programmes)" else " · User",
                        fontSize = 12.sp,
                        color = KindMutedBrown
                    )
                }
            }

            // TOTAL DONATIONS CARD (soft peach)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFE9DF)
                )
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "TOTAL DONATIONS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF8D4936)
                    )

                    Text(
                        text = "RM ${viewModel.getTotalDonations()}",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = KindTerracotta
                    )

                    Text(
                        text = "${viewModel.donations.size} donation(s) made",
                        fontSize = 12.sp,
                        color = KindMutedBrown
                    )
                }
            }

            Text(
                text = "My Activities",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = KindDarkBrown,
                modifier = Modifier.padding(top = 26.dp, bottom = 8.dp)
            )

            ProfileLink(
                icon = KindFundIcons.History,
                title = "Donation History",
                subtitle = "View all your previous donations",
                onClick = onDonationHistoryClick
            )

            ProfileLink(
                icon = KindFundIcons.HeartOutline,
                title = "Saved Programmes",
                subtitle = "${viewModel.savedIds.size} favourite programme(s)",
                onClick = onSavedClick
            )

            ProfileLink(
                icon = KindFundIcons.Trophy,
                title = "Achievements",
                subtitle = "Programmes that reached their goal",
                onClick = onAchievementsClick
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = Color(0xFFF1E5DF)
            )

            // LOG OUT -> back to the login page
            ProfileLink(
                icon = KindFundIcons.Logout,
                title = "Log Out",
                subtitle = "Log in with another account",
                onClick = onLogoutClick
            )
        }
    }
}

// One row in "My Activities"
@Composable
fun ProfileLink(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 13.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = KindTerracotta
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                color = KindDarkBrown
            )

            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = KindMutedBrown
            )
        }

        Text(
            text = "›",
            fontSize = 24.sp,
            color = KindMutedBrown
        )
    }
}

// PROFILE PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true, name = "Profile Screen")
@Composable
fun ProfilePreview() {
    val viewModel = ProgrammeViewModel()
    viewModel.login("admin1", viewModel.demoPassword)

    A216554_Rimaniza_Project1Theme {
        ProfileScreen(
            viewModel = viewModel,
            onHomeClick = {},
            onExploreClick = {},
            onAddClick = {},
            onAchievementsClick = {},
            onDonationHistoryClick = {},
            onSavedClick = {},
            onLogoutClick = {}
        )
    }
}
