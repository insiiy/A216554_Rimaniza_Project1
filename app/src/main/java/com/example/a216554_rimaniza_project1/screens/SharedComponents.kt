package com.example.a216554_rimaniza_project1.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.data.Programme
import com.example.a216554_rimaniza_project1.ui.icons.KindFundIcons
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel
import kotlinx.coroutines.delay

// Colours that are reused on many screens
val KindCream = Color(0xFFFFF8F6)
val KindCardWhite = Color(0xFFFFFDFC)
val KindTerracotta = Color(0xFFC96F55)
val KindDarkBrown = Color(0xFF231917)
val KindMutedBrown = Color(0xFF53433F)
val KindTrack = Color(0xFFF1E9E3)

// ---------------------------------------------------------------
// PROGRESS COLOURS
// The bar starts red when a programme has very little money,
// then turns orange → yellow → light green → green as it fills up.
// The tag on the picture uses the SAME colour, so they always match.
// ---------------------------------------------------------------
fun progressColorFor(percent: Int): Color {
    return when {
        percent < 20 -> Color(0xFFE85D5D)   // red
        percent < 40 -> Color(0xFFF39A58)   // orange
        percent < 60 -> Color(0xFFF1D34F)   // yellow
        percent < 80 -> Color(0xFFA8CF75)   // light green
        else -> Color(0xFF42A96C)           // green
    }
}

// Word shown inside the tag on top of the picture
fun statusFor(percent: Int): String {
    return when {
        percent < 20 -> "Urgent"
        percent < 40 -> "Needs Help"
        percent < 60 -> "In Progress"
        percent < 80 -> "Getting There"
        percent < 100 -> "Almost There"
        else -> "Completed"
    }
}

// White text is hard to read on yellow / light green, so we use dark text there
fun tagTextColorFor(percent: Int): Color {
    return if (percent in 40..79) KindDarkBrown else Color.White
}

// ---------------------------------------------------------------
// PROGRAMME CARD
// Used on Home (Recommended), Explore, Saved and Achievement,
// so every list of programmes looks the same.
// ---------------------------------------------------------------
@Composable
fun ProgrammeCard(
    programme: Programme,
    viewModel: ProgrammeViewModel,
    onViewClick: () -> Unit
) {
    val isSaved = viewModel.isSaved(programme.id)
    val raised = viewModel.getRaisedFor(programme.id)
    val progress = viewModel.getProgress(programme)
    val percent = (progress * 100).toInt()

    // animateColorAsState makes the colour change smoothly when a donation is made
    val progressColor by animateColorAsState(
        targetValue = progressColorFor(percent),
        label = "progressColor"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(top = 14.dp, bottom = 4.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = KindCardWhite
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .animateContentSize()
        ) {

            // PICTURE + STATUS TAG (top right)
            Box {
                Image(
                    painter = painterResource(id = programme.imageRes),
                    contentDescription = programme.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(12.dp))
                        // Tap the picture = open programme, double tap = save it
                        .pointerInput(programme.id) {
                            detectTapGestures(
                                onTap = { onViewClick() },
                                onDoubleTap = { viewModel.toggleSaved(programme.id) }
                            )
                        },
                    contentScale = ContentScale.Crop
                )

                // The tag has the same colour as the progress bar
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(progressColor)//TAG
                        .padding(horizontal = 11.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = statusFor(percent),
                        color = tagTextColorFor(percent),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // CATEGORY (the group the programme belongs to)
            Text(
                text = programme.category.uppercase(),
                color = MaterialTheme.colorScheme.primary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(top = 14.dp)
            )

            // TITLE + HEART BUTTON beside it
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = programme.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = { viewModel.toggleSaved(programme.id) }
                ) {
                    Icon(
                        imageVector = if (isSaved) KindFundIcons.HeartFilled else KindFundIcons.HeartOutline,
                        contentDescription = if (isSaved) "Remove from saved" else "Save programme",
                        tint = if (isSaved) KindTerracotta else KindMutedBrown
                    )
                }
            }

            // DESCRIPTION
            Text(
                text = programme.description,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            // DONATION PROGRESS
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Donation progress",
                    fontSize = 12.sp,
                    color = KindDarkBrown
                )

                Text(
                    text = "$percent%",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = progressColor
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(20.dp)),
                color = progressColor, // PROGRESS BAR
                trackColor = KindTrack
            )

            Text(
                text = "RM $raised raised of RM ${programme.goal}",
                fontSize = 11.sp,
                color = KindMutedBrown,
                modifier = Modifier.padding(top = 7.dp)
            )

            // VIEW PROGRAMME BUTTON
            Button(
                onClick = onViewClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 14.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (viewModel.isCompleted(programme)) {
                        "View Completed Programme"
                    } else {
                        "View Programme  →"
                    },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ---------------------------------------------------------------
// BOTTOM NAVIGATION
// Home | Explore | Add (admin only) | Achievement | Profile
// All icons use the same grey / terracotta tint so they match.
// ---------------------------------------------------------------
@Composable
fun KindFundBottomBar(
    selected: String,
    isAdmin: Boolean,
    onHomeClick: () -> Unit,
    onExploreClick: () -> Unit,
    onAddClick: () -> Unit,
    onAchievementsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    // Same colours for every tab: terracotta when selected, grey when not
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = KindTerracotta,
        selectedTextColor = KindTerracotta,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
        indicatorColor = Color(0xFFFFDBD2)
    )

    NavigationBar(
        containerColor = Color(0xFFFFFBF8),
        tonalElevation = 5.dp
    ) {
        NavigationBarItem(
            selected = selected == "Home",
            onClick = onHomeClick,
            icon = { Icon(KindFundIcons.Home, contentDescription = "Home") },
            label = { Text("Home", fontSize = 10.sp) },
            colors = itemColors
        )

        NavigationBarItem(
            selected = selected == "Explore",
            onClick = onExploreClick,
            icon = { Icon(KindFundIcons.Search, contentDescription = "Explore") },
            label = { Text("Explore", fontSize = 10.sp) },
            colors = itemColors
        )

        // Only the admin sees the Add button. Normal users cannot add programmes.
        if (isAdmin) {
            NavigationBarItem(
                selected = selected == "Add",
                onClick = onAddClick,
                icon = {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(KindTerracotta),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            KindFundIcons.Add,
                            contentDescription = "Add programme",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                },
                label = { Text("Add", fontSize = 10.sp) },
                colors = itemColors
            )
        }

        // Trophy is now a plain outline icon, same style as the others
        NavigationBarItem(
            selected = selected == "Achievement",
            onClick = onAchievementsClick,
            icon = { Icon(KindFundIcons.Trophy, contentDescription = "Achievement") },
            label = { Text("Achievement", fontSize = 10.sp, maxLines = 1) },
            colors = itemColors
        )

        NavigationBarItem(
            selected = selected == "Profile",
            onClick = onProfileClick,
            icon = { Icon(KindFundIcons.Person, contentDescription = "Profile") },
            label = { Text("Profile", fontSize = 10.sp) },
            colors = itemColors
        )
    }
}

// ---------------------------------------------------------------
// TOP NOTIFICATION
// Slides down from the top whenever the user saves / removes a programme,
// donates, or (admin) adds a programme. It hides itself after 2.5 seconds.
// It sits above every screen (see Navigation.kt), so it still shows
// even when the app moves to another page, e.g. after donating.
// ---------------------------------------------------------------
@Composable
fun TopNotificationBanner(
    viewModel: ProgrammeViewModel,
    modifier: Modifier = Modifier
) {
    val message = viewModel.notificationMessage

    // Keep the last message so the text does not disappear while the banner slides away.
    // (A plain array is used on purpose: changing it does not cause an extra redraw.)
    val lastShown = remember { arrayOf("") }
    if (message != null) {
        lastShown[0] = message
    }
    val lastMessage = lastShown[0]

    // Each new notification restarts the 2.5 second timer
    LaunchedEffect(viewModel.notificationCount) {
        if (viewModel.notificationMessage != null) {
            delay(2500)
            viewModel.clearNotification()
        }
    }

    AnimatedVisibility(
        visible = message != null,
        modifier = modifier,
        enter = slideInVertically { fullHeight -> -fullHeight } + fadeIn(),
        exit = slideOutVertically { fullHeight -> -fullHeight } + fadeOut()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = KindDarkBrown
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(KindTerracotta),
                    contentAlignment = Alignment.Center
                ) {
                    Text("✓", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = lastMessage,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
