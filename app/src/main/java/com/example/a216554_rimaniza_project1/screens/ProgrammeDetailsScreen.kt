package com.example.a216554_rimaniza_project1.screens


import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.data.Programme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

import android.annotation.SuppressLint
import androidx.compose.ui.tooling.preview.Preview
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme

@Composable
fun ProgrammeDetailsScreen(
    programme: Programme,
    viewModel: ProgrammeViewModel,
    onBackClick: () -> Unit,
    onDonateClick: () -> Unit
) {
    Scaffold(
        containerColor = Color(0xFFFFF8F6)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .animateContentSize()
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            TextButton(onClick = onBackClick) {
                Text(
                    "← Back",
                    color = Color(0xFFC96F55)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF8F2)
                )
            ) {
                Image(
                    painter = painterResource(programme.imageRes),
                    contentDescription = programme.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                programme.category.uppercase(),
                color = Color(0xFFC96F55),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(7.dp))

            Text(
                programme.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF231917)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                programme.description,
                fontSize = 15.sp,
                color = Color(0xFF53433F)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // DONATION PROGRESS CARD
            // Same colours as the cards on Home / Explore (red -> green as it fills up)
            val raisedAmount = viewModel.getRaisedFor(programme.id) //Asks the ViewModel how much money this programme has collected
            //Example: it already had RM 450 and someone donated RM 200, so raisedAmount = 650.
            val progressValue = viewModel.getProgress(programme) // Asks the ViewModel how full the bar should be, as a number between 0.0 and 1.0. It works out raised ÷ goal.
            //Example: 650 ÷ 900 = 0.72. The LinearProgressIndicator needs this 0-to-1 number, where 0.72 means the bar is 72% full.
            val progressPercent = (progressValue * 100).toInt() // Turns that number into a normal percentage for people to read.
            val progressTint = progressColorFor(progressPercent) //Picks the colour from the percentage, using the function in SharedComponents.kt lines 48–56

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFDFC)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Donation progress",
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF231917)
                        )

                        Text(
                            "$progressPercent%",
                            color = progressTint,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progressValue },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp)
                            .clip(RoundedCornerShape(20.dp)),
                        color = progressTint,
                        trackColor = Color(0xFFF1E9E3)
                    )

                    Text(
                        "RM $raisedAmount raised of RM ${programme.goal}",
                        fontSize = 12.sp,
                        color = Color(0xFF53433F),
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    Text(
                        statusFor(progressPercent),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = progressTint,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF8F2)
                ),
                border = BorderStroke(
                    1.dp,
                    Color(0xFFF1E5DF)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 0.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        "About This Programme",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF231917)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        programme.details,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = Color(0xFF53433F)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    viewModel.toggleSaved(programme.id)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .animateContentSize(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (viewModel.isSaved(programme.id)) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    },
                    contentColor = if (viewModel.isSaved(programme.id)) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            ) {
                Text(
                    text = if (viewModel.isSaved(programme.id)) {
                        "♥ Remove from Saved"
                    } else {
                        "♡ Save Programme"
                    },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Donate button turns off once the goal is reached
            Button(
                onClick = onDonateClick,
                enabled = !viewModel.isCompleted(programme),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .animateContentSize(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = if (viewModel.isCompleted(programme)) {
                        "Goal Achieved ✓"
                    } else {
                        "Donate to This Programme"
                    },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            } // end of Donate button

            // DELETE BUTTON (admin only)
            // Normal users never see this. Tapping it first asks "Are you sure?".
            if (viewModel.isAdmin) {
                var showDeleteDialog by remember { mutableStateOf(false) }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = { showDeleteDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, Color(0xFFB3261E)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFFB3261E)
                    )
                ) {
                    Text(
                        text = "Delete Programme",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Pop-up box to confirm before deleting
                if (showDeleteDialog) {
                    AlertDialog(
                        onDismissRequest = { showDeleteDialog = false },
                        title = { Text("Delete this programme?") },
                        text = { Text("\"${programme.title}\" will be removed from the app.") },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    showDeleteDialog = false
                                    viewModel.deleteProgramme(programme.id) // remove it from the ViewModel
                                    onBackClick()                           // go back to the previous page
                                }
                            ) {
                                Text("Delete", color = Color(0xFFB3261E), fontWeight = FontWeight.Bold)
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDeleteDialog = false }) {
                                Text("Cancel")
                            }
                        }
                    )
                }
            } // end of admin-only Delete section

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

// PROGRAMME DETAILS PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Programme Details"
)
@Composable
fun ProgrammeDetailsPreview() {
    val viewModel = ProgrammeViewModel()
    val programme = viewModel.getProgramme(1)!!

    A216554_Rimaniza_Project1Theme {
        ProgrammeDetailsScreen(
            programme = programme,
            viewModel = viewModel,
            onBackClick = {},
            onDonateClick = {}
        )
    }
}