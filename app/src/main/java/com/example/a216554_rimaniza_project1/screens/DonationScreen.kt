package com.example.a216554_rimaniza_project1.screens


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.R
import com.example.a216554_rimaniza_project1.data.Programme

import android.annotation.SuppressLint
import androidx.compose.ui.tooling.preview.Preview
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

// DONATION PAGE
@Composable
fun DonationScreen(
    programme: Programme,
    viewModel: ProgrammeViewModel,
    onBackClick: () -> Unit,
    onDonationComplete: () -> Unit
) {
    var donationAmount by remember { mutableFloatStateOf(50f) }

    // "Card" or "Online Banking"
    var paymentMethod by remember { mutableStateOf("Card") }

    val remaining = viewModel.getRemaining(programme)

    Scaffold(
        containerColor = Color(0xFFFFF8F6)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextButton(
                onClick = onBackClick,
                modifier = Modifier.align(Alignment.Start)
            ) {
                Text(
                    "← Back",
                    color = Color(0xFFC96F55)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Make a Difference ♥",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF231917)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Your kindness can help support this programme.",
                fontSize = 14.sp,
                color = Color(0xFF53433F)
            )

            Spacer(modifier = Modifier.height(25.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF8F2)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        "SUPPORTING PROGRAMME",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC96F55),
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        programme.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF231917)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        "RM $remaining more needed to reach the goal",
                        fontSize = 12.sp,
                        color = Color(0xFF53433F)
                    )
                }
            }

            Spacer(modifier = Modifier.height(35.dp))

            Text(
                "Choose Your Donation Amount",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF231917)
            )

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                "RM ${donationAmount.toInt()}",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFC96F55)
            )

            Slider(
                value = donationAmount,
                onValueChange = {
                    donationAmount = it //app updates when slider is moved
                },
                valueRange = 10f..1000f, //set the range (maximum RM 1000)
                steps = 98, // 98 stops in between = moves in RM 10 jumps (10, 20, 30 ... 1000)
                colors = SliderDefaults.colors(
                    thumbColor = MaterialTheme.colorScheme.primary,
                    activeTrackColor = MaterialTheme.colorScheme.primary,
                    inactiveTrackColor = MaterialTheme.colorScheme.secondaryContainer
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("RM 10", color = MaterialTheme.colorScheme.onSurface)
                Text("RM 1000", color = MaterialTheme.colorScheme.onSurface)
            }

            Spacer(modifier = Modifier.height(30.dp))

            // PAYMENT METHOD
            Text(
                "Payment Method",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF231917),
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFDFC)
                ),
                border = BorderStroke(1.dp, Color(0xFFF1E5DF)),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {
                Column(modifier = Modifier.padding(vertical = 6.dp)) {

                    // Card option with the Visa / Mastercard logo on the right
                    PaymentOption(
                        title = "Card",
                        subtitle = "Debit / credit card",
                        logoRes = R.drawable.visa_mastercard,
                        selected = paymentMethod == "Card",
                        onClick = { paymentMethod = "Card" }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = Color(0xFFF1E5DF)
                    )

                    // Online Banking option with its logo on the right
                    PaymentOption(
                        title = "Online Banking",
                        subtitle = "Pay through your bank (FPX)",
                        logoRes = R.drawable.online_banking,
                        selected = paymentMethod == "Online Banking",
                        onClick = { paymentMethod = "Online Banking" }
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // If the programme already reached its goal we stop new donations
            if (remaining == 0) {
                Text(
                    "This programme has reached its goal. Thank you for caring!",
                    fontSize = 13.sp,
                    color = Color(0xFF368E61),
                    modifier = Modifier.padding(bottom = 10.dp)
                )
            }

            // CONFIRM -> save the donation, then go to Donation History
            Button(
                onClick = {
                    viewModel.addDonation(
                        programmeId = programme.id,
                        programmeTitle = programme.title,
                        amount = donationAmount.toInt(),
                        paymentMethod = paymentMethod
                    )

                    onDonationComplete()
                },
                enabled = remaining > 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC96F55)
                )
            ) {
                Text(
                    "Confirm Donation – RM ${donationAmount.toInt()}",
                    fontSize = 14.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

        }
    }
}

// ONE PAYMENT ROW: radio button, name, and a small logo on the right side
@Composable
fun PaymentOption(
    title: String,
    subtitle: String,
    logoRes: Int,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(
                    selectedColor = Color(0xFFC96F55)
                )
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF231917)
                )

                Text(
                    subtitle,
                    fontSize = 11.sp,
                    color = Color(0xFF53433F)
                )
            }

            Image(
                painter = painterResource(logoRes),
                contentDescription = "$title logo",
                modifier = Modifier
                    .padding(end = 8.dp)
                    .width(64.dp)
                    .height(28.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}

// DONATION PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Donation Screen"
)
@Composable
fun DonationPreview() {
    val viewModel = ProgrammeViewModel()
    val programme = viewModel.getProgramme(1)!!

    A216554_Rimaniza_Project1Theme {
        DonationScreen(
            programme = programme,
            viewModel = viewModel,
            onBackClick = {},
            onDonationComplete = {}
        )
    }
}
