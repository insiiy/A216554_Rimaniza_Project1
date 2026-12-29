package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

// ADD PROGRAMME PAGE (admin only)
@Composable
fun AddProgrammeScreen(
    viewModel: ProgrammeViewModel,
    onBackClick: () -> Unit,
    onSaved: () -> Unit
) {
    // Form fields
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var goalText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(viewModel.categoryOptions.first()) }

    // Validation
    val goal = goalText.toIntOrNull()
    val titleError = title.isBlank()
    val descError = description.isBlank()
    val goalError = goal == null || goal <= 0
    val formValid = !titleError && !descError && !goalError

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            TextButton(onClick = onBackClick) {
                Text("← Back", color = MaterialTheme.colorScheme.primary)
            }

            Text(
                "Add a Programme",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                "Know a community in need? Add it so others can help.",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(20.dp))

            //PROGRAME TITTLE
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Programme Title *") },
                singleLine = true,
                isError = titleError,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            //DESC
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Short Description *") },
                minLines = 3,
                isError = descError,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            //GOAL
            OutlinedTextField(
                value = goalText,
                onValueChange = { goalText = it.filter { c -> c.isDigit() } },
                label = { Text("Fundraising Goal (RM) *") },
                singleLine = true,
                isError = goalError,
                supportingText = { if (goalError) Text("Enter a number more than 0") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            //CATEGORY
            Text(
                "Category",
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))

            // CATEGORY CHIPS
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                viewModel.categoryOptions.forEach { option ->
                    FilterChip(
                        selected = category == option,
                        onClick = { category = option },
                        label = { Text(option) }
                    )
                }
            }



            Spacer(modifier = Modifier.height(24.dp))

            // SAVE -> ADD programme to ViewModel, then go back
            Button(
                onClick = {
                    viewModel.addProgramme(
                        title = title.trim(),
                        category = category,
                        description = description.trim(),
                        goal = goal ?: 0
                    )
                    onSaved()
                },
                enabled = formValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Add Programme", fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ADD PROGRAMME PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true, name = "Add Programme")
@Composable
fun AddProgrammePreview() {
    A216554_Rimaniza_Project1Theme {
        AddProgrammeScreen(
            viewModel = ProgrammeViewModel(),
            onBackClick = {},
            onSaved = {}
        )
    }
}
