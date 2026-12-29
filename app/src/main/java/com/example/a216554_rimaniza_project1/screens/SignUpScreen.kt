package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

// SIGN UP PAGE
// 1. Choose Admin or User with the toggle at the top
// 2. Fill in full name, username, password and confirm password
// 3. The username box shows ✓ (free) or ✕ (already used)
// 4. The coloured bar shows how strong the password is
// 5. "Create my account" only turns on when everything is correct.
//    The new account is logged in straight away and goes to Home.
@Composable
fun SignUpScreen(
    viewModel: ProgrammeViewModel,
    onBackClick: () -> Unit,
    onSignUpSuccess: () -> Unit,
    onLoginClick: () -> Unit
) {
    var selectedRole by remember { mutableStateOf("User") }
    var fullName by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    // RULES (checked again every time the person types)
    val usernameTyped = username.isNotBlank()
    val usernameOk = usernameTyped &&
            !username.trim().contains(" ") &&
            !viewModel.isUsernameTaken(username)
    val longEnough = password.length >= 6
    val passwordsMatch = password.isNotEmpty() && password == confirmPassword

    val canCreate = fullName.isNotBlank() && usernameOk && longEnough && passwordsMatch

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // ROUND BACK BUTTON
            Surface(
                onClick = onBackClick,
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 3.dp,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("←", fontSize = 20.sp, color = KindDarkBrown)
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Join KindFund",
                fontSize = 30.sp,
                fontWeight = FontWeight.Black,
                color = KindDarkBrown
            )

            Text(
                text = "Create your account and start helping today 🌱",
                fontSize = 14.sp,
                color = KindMutedBrown,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ADMIN / USER TOGGLE
            Text(
                text = "I am joining as",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = KindDarkBrown
            )

            Spacer(modifier = Modifier.height(8.dp))

            //TOGGLE
            RoleToggle(
                selectedRole = selectedRole,
                onRoleChange = { selectedRole = it }
            )

            Text(
                text = if (selectedRole == "Admin") {
                    "Admins can add new programmes."
                } else {
                    "Users can browse, save and donate."
                },
                fontSize = 11.sp,
                color = KindMutedBrown,
                modifier = Modifier.padding(top = 6.dp, start = 4.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // FULL NAME
            KindField(
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = "Full name",
                emoji = "🙂"
            )

            Spacer(modifier = Modifier.height(12.dp))

            // USERNAME (this is the name shown on the Profile page)
            KindField(
                value = username,
                onValueChange = {
                    username = it
                    errorMessage = ""
                },
                placeholder = "Username (e.g. admin2)",
                icon = KindFundIcons.Person,
                trailing = {
                    // ✓ when free, ✕ when already used or has spaces
                    if (usernameTyped) {
                        Text(
                            text = if (usernameOk) "✓" else "✕",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (usernameOk) Color(0xFF368E61) else Color(0xFFB3261E),
                            modifier = Modifier.padding(end = 12.dp)
                        )
                    }
                }
            )

            if (usernameTyped && !usernameOk) {
                SmallHint(
                    text = if (username.trim().contains(" ")) {
                        "Username cannot have spaces"
                    } else {
                        "This username is already taken"
                    },
                    good = false
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // PASSWORD + STRENGTH BAR
            KindPasswordField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Password (min. 6 characters)"
            )

            if (password.isNotEmpty()) {
                PasswordStrengthBar(password = password)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // CONFIRM PASSWORD
            KindPasswordField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                placeholder = "Type password again"
            )

            if (confirmPassword.isNotEmpty()) {
                SmallHint(
                    text = if (passwordsMatch) "Passwords match" else "Passwords do not match",
                    good = passwordsMatch
                )
            }

            if (errorMessage.isNotEmpty()) {
                SmallHint(text = errorMessage, good = false)
            }

            Spacer(modifier = Modifier.height(26.dp))

            // CREATE ACCOUNT BUTTON
            Button(
                onClick = {
                    // The ViewModel saves the account and logs the person in
                    val error = viewModel.signUp(fullName, username, password, selectedRole)
                    if (error == null) {
                        onSignUpSuccess()
                    } else {
                        errorMessage = error
                    }
                },
                enabled = canCreate,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = KindTerracotta,
                    disabledContainerColor = KindTerracotta.copy(alpha = 0.35f),
                    disabledContentColor = Color.White
                )
            ) {
                Text(
                    text = "Create my account",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // BACK TO LOGIN
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Already a member? ",
                    fontSize = 13.sp,
                    color = KindMutedBrown
                )

                Text(
                    text = "Log in here",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = KindTerracotta,
                    modifier = Modifier.clickable { onLoginClick() }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

// Pill with two halves: the chosen side slides to terracotta
@Composable
fun RoleToggle(
    selectedRole: String,
    onRoleChange: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(50))
            .clip(RoundedCornerShape(50))
            .background(Color.White)
            .padding(5.dp)
    ) {
        listOf("User" to "🙋 User", "Admin" to "🛡️ Admin").forEach { (role, label) ->
            val isSelected = selectedRole == role

            // Smooth colour change when switching
            val bgColor by animateColorAsState(
                targetValue = if (isSelected) KindTerracotta else Color.White,
                label = "roleBackground"
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(42.dp)
                    .clip(RoundedCornerShape(50))
                    .background(bgColor)
                    .clickable { onRoleChange(role) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else KindMutedBrown
                )
            }
        }
    }
}

// 3-part bar: Weak (red) → Okay (orange) → Strong (green)
// Points: 6+ characters, has a number, 10+ characters
@Composable
fun PasswordStrengthBar(password: String) {
    var score = 0
    if (password.length >= 6) score++ // 6  char
    if (password.any { it.isDigit() }) score++ // ada digit
    if (password.length >= 10) score++ // lebih 10

    val (label, colour) = when (score) {
        0, 1 -> "Weak" to Color(0xFFE85D5D)
        2 -> "Okay" to Color(0xFFF39A58)
        else -> "Strong" to Color(0xFF42A96C)
    }

    Column(modifier = Modifier.padding(top = 8.dp, start = 4.dp, end = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(3) { index ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(5.dp)
                        .clip(RoundedCornerShape(50))
                        .background(if (index < maxOf(score, 1)) colour else Color(0xFFF1E9E3))
                )
            }
        }

        Text(
            text = "Password strength: $label",
            fontSize = 11.sp,
            color = colour,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

// Small green (good) or red (problem) line under a box
@Composable
fun SmallHint(text: String, good: Boolean) {
    Text(
        text = if (good) "✓ $text" else "! $text",
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = if (good) Color(0xFF368E61) else Color(0xFFB3261E),
        modifier = Modifier.padding(top = 6.dp, start = 6.dp)
    )
}

// SIGN UP PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true, name = "Sign Up Screen")
@Composable
fun SignUpPreview() {
    A216554_Rimaniza_Project1Theme {
        SignUpScreen(
            viewModel = ProgrammeViewModel(),
            onBackClick = {},
            onSignUpSuccess = {},
            onLoginClick = {}
        )
    }
}