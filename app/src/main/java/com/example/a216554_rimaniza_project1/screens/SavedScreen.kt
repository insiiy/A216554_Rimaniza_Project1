
package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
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
import androidx.compose.ui.tooling.preview.Preview
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

@Composable
fun SavedScreen(
    viewModel: ProgrammeViewModel,
    onProgrammeClick: (Int) -> Unit,
    onBackClick: () -> Unit
) {
    // This page opens from Profile -> Saved Programmes
    val savedProgrammes = viewModel.getSavedProgrammes()

    Scaffold(
        containerColor = Color(0xFFFFF8F6)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // BACK BUTTON
            TextButton(
                onClick = onBackClick,
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text(
                    text = "← Back",
                    color = Color(0xFFC96F55)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "🔖 Saved Programmes",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFC96F55),
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Text(
                text = "Your favourite community support programmes.",
                fontSize = 13.sp,
                color = Color(0xFF53433F),
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .padding(top = 6.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (savedProgrammes.isEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFF8F2)
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "🔖",
                            fontSize = 42.sp,
                            color = Color(0xFFC96F55)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "No Saved Programmes Yet",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF231917)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Explore programmes and tap the ♡ heart to add them to your favourites.",
                            fontSize = 13.sp,
                            color = Color(0xFF53433F)
                        )
                    }
                }
            } else {
                Text(
                    text = "${savedProgrammes.size} Saved Programme(s)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF231917),
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                savedProgrammes.forEach { programme ->
                    // Tap the heart on the card to remove it from Saved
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

// SAVED PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Saved Screen"
)
@Composable
fun SavedPreview() {
    val viewModel = ProgrammeViewModel()

    viewModel.toggleSaved(1)
    viewModel.toggleSaved(2)

    A216554_Rimaniza_Project1Theme {
        SavedScreen(
            viewModel = viewModel,
            onProgrammeClick = {},
            onBackClick = {}
        )
    }
}
