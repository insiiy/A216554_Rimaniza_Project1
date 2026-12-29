
package com.example.a216554_rimaniza_project1.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import android.annotation.SuppressLint
import androidx.compose.ui.tooling.preview.Preview
import com.example.a216554_rimaniza_project1.data.DonationRecord
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

@Composable
fun DonationHistoryScreen(
    viewModel: ProgrammeViewModel,
    onBackClick: () -> Unit
) {

    // Retrieve donations from ViewModel
    val donations: List<DonationRecord> = viewModel.donations

    // Calculate total donations
    val totalDonations = viewModel.getTotalDonations()

    Scaffold(
        containerColor = Color(0xFFFFF8F6)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            // BACK BUTTON
            TextButton(
                onClick = onBackClick
            ) {
                Text(
                    text = "← Back",
                    color = Color(0xFFC96F55)
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            // PAGE TITLE
            Text(
                text = "My Donation History",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF231917)
            )

            Text(
                text = "Thank you for making a difference!",
                fontSize = 14.sp,
                color = Color(0xFF53433F)
            )

            Spacer(modifier = Modifier.height(25.dp))

            // TOTAL DONATION CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFC96F55)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 5.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "TOTAL DONATIONS",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "RM $totalDonations",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "${donations.size} donation(s) made",
                        fontSize = 13.sp,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // DONATION LIST TITLE
            Text(
                text = "Your Donations",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF231917)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // EMPTY STATE
            if (donations.isEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFF8F2)
                    )
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(25.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "$",
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFC96F55)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "No Donations Yet",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF231917)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Your donation records will appear here.",
                            fontSize = 13.sp,
                            color = Color(0xFF53433F)
                        )
                    }
                }

            } else {

                // DISPLAY EACH DONATION
                donations.forEach { donation ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(16.dp),
                        // thin terracotta outline around each record
                        border = BorderStroke(1.dp, Color(0xFFC96F55)),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFF8F2)
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = donation.programmeTitle,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF231917)
                                )

                                Text(
                                    text = "Donation ID: ${donation.id}",
                                    fontSize = 11.sp,
                                    color = Color(0xFF53433F)
                                )

                                // Shows how the user paid (Card / Online Banking)
                                Text(
                                    text = "Paid by: ${donation.paymentMethod}",
                                    fontSize = 11.sp,
                                    color = Color(0xFF53433F)
                                )
                            }

                            Text(
                                text = "RM ${donation.amount}",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC96F55)
                            )
                        }
                    }
                }
            }
        }
    }
}

// DONATION HISTORY PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true, name = "Donation History")
@Composable
fun DonationHistoryPreview() {
    val viewModel = ProgrammeViewModel()
    viewModel.login("user1", viewModel.demoPassword)
    viewModel.addDonation(1, "Community Food Assistance", 50, "Card")

    A216554_Rimaniza_Project1Theme {
        DonationHistoryScreen(
            viewModel = viewModel,
            onBackClick = {}
        )
    }
}
