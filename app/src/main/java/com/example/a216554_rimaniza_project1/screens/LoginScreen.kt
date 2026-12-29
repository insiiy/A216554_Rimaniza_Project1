package com.example.a216554_rimaniza_project1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216554_rimaniza_project1.ui.icons.KindFundIcons
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

// Soft cream-to-peach background used on Login and Sign Up
val AuthBackground = Brush.verticalGradient(
    colors = listOf(Color(0xFFFFF8F6), Color(0xFFFFE9DF))
)

// LOGIN PAGE
// The person types their USERNAME (e.g. admin1) and password.
// The app finds that account, so it knows:
//   - the name to show on Profile ("Hello, admin1")
//   - if they are Admin (can add programmes) or User
//   - which saved programmes and donations belong to them
// The two "demo" chips at the bottom fill in a ready-made account with one tap.
@Composable
fun LoginScreen(
    viewModel: ProgrammeViewModel,
    onLoginSuccess: () -> Unit,
    onSignUpClick: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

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
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // LOGO in the middle
            KindFundLogo()

            Spacer(modifier = Modifier.height(36.dp))

            // HEADING (left side)
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Log in",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black,
                    color = KindDarkBrown
                )

                Text(
                    text = "Good to see you again 👋",
                    fontSize = 14.sp,
                    color = KindMutedBrown,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // USERNAME
            KindField(
                value = username,
                onValueChange = {
                    username = it
                    errorMessage = ""
                },
                placeholder = "Username",
                icon = KindFundIcons.Person
            )

            Spacer(modifier = Modifier.height(12.dp))

            // PASSWORD
            KindPasswordField(
                value = password,
                onValueChange = {
                    password = it
                    errorMessage = ""
                },
                placeholder = "Password"
            )

            // ERROR (shown in a small pink box when login fails)
            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    fontSize = 12.sp,
                    color = Color(0xFFB3261E),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFFE4E1))
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            // LOG IN BUTTON (pill shape)
            Button(
                onClick = {
                    // The ViewModel checks the username + password for us
                    val error = viewModel.login(username, password)
                    if (error == null) {
                        onLoginSuccess()
                    } else {
                        errorMessage = error
                    }
                },
                enabled = username.isNotBlank() && password.isNotBlank(),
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
                    text = "Log in  →",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // "or" line in the middle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFE8CFC6))
                Text(
                    text = "  or  ",
                    fontSize = 12.sp,
                    color = KindMutedBrown
                )
                HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFE8CFC6))
            }

            // GO TO SIGN UP
            OutlinedButton(
                onClick = onSignUpClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.5.dp, KindTerracotta)
            ) {
                Text(
                    text = "Create a new account",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = KindTerracotta
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // DEMO ACCOUNTS: tap a chip to fill in the boxes automatically
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.7f)
                )
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp), // full width so everything sits in the middle
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Demo account",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = KindDarkBrown
                    )

                    Row(
                        modifier = Modifier.padding(top = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        DemoChip(label = "🛡️ admin1") {
                            username = "admin1"
                            password = viewModel.demoPassword
                            errorMessage = ""
                        }

                        DemoChip(label = "🙋 user1") {
                            username = "user1"
                            password = viewModel.demoPassword
                            errorMessage = ""
                        }
                    }

                    Text(
                        text = "Password: ${viewModel.demoPassword}",
                        fontSize = 11.sp,
                        color = KindMutedBrown,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ---------------------------------------------------------------
// PIECES SHARED BY LOGIN AND SIGN UP
// ---------------------------------------------------------------

// Big rounded square with a heart, app name and a short tagline under it
@Composable
fun KindFundLogo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(76.dp)
                .shadow(10.dp, RoundedCornerShape(24.dp))
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFFE08A6E), KindTerracotta)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("♥", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
        }

        Text(
            text = "KindFund",
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = KindDarkBrown,
            modifier = Modifier.padding(top = 12.dp)
        )

        Text(
            text = "Small acts, big change.",
            fontSize = 12.sp,
            color = KindMutedBrown,
            textAlign = TextAlign.Center
        )
    }
}

// Rounded white box with no outline line (just a soft shadow)
@Composable
fun KindField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector? = null,
    emoji: String? = null,
    trailing: @Composable (() -> Unit)? = null
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = KindMutedBrown.copy(alpha = 0.7f)) },
        leadingIcon = {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = KindTerracotta)
            } else if (emoji != null) {
                Text(emoji, fontSize = 17.sp)
            }
        },
        trailingIcon = trailing,
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = kindFieldColors()
    )
}

// Same rounded box, but hides the password. The eye button shows / hides it.
@Composable
fun KindPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    var visible by remember { mutableStateOf(false) }

    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = KindMutedBrown.copy(alpha = 0.7f)) },
        leadingIcon = { Text("🔑", fontSize = 17.sp) },
        trailingIcon = {
            TextButton(onClick = { visible = !visible }) {
                Text(
                    text = if (visible) "🙈" else "👁",
                    fontSize = 17.sp
                )
            }
        },
        singleLine = true,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = kindFieldColors()
    )
}

// White boxes with the underline removed
@Composable
fun kindFieldColors() = TextFieldDefaults.colors(
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color.White,
    disabledContainerColor = Color.White,
    focusedIndicatorColor = Color.Transparent,
    unfocusedIndicatorColor = Color.Transparent,
    disabledIndicatorColor = Color.Transparent,
    cursorColor = KindTerracotta,
    focusedTextColor = KindDarkBrown,
    unfocusedTextColor = KindDarkBrown
)

// Small rounded button for the demo accounts
@Composable
fun DemoChip(label: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = Color(0xFFFFDBD2)
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = KindDarkBrown,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

// LOGIN PREVIEW
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true, name = "Login Screen")
@Composable
fun LoginPreview() {
    A216554_Rimaniza_Project1Theme {
        LoginScreen(
            viewModel = ProgrammeViewModel(),
            onLoginSuccess = {},
            onSignUpClick = {}
        )
    }
}