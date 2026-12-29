package com.example.a216554_rimaniza_project1.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a216554_rimaniza_project1.screens.*
import com.example.a216554_rimaniza_project1.viewmodel.ProgrammeViewModel

// Bottom bar tabs use this so pressing tabs many times does not pile up
// lots of screens behind each other. It always goes back to Home as the base.
private fun NavHostController.navigateTab(route: String) {
    navigate(route) {
        popUpTo("home")
        launchSingleTop = true
    }
}

@Composable
fun KindFundNavigation() {

    val navController = rememberNavController()

    // One ViewModel shared by every screen
    val programmeViewModel: ProgrammeViewModel = viewModel()

    // Box lets the notification banner float ON TOP of whatever screen is showing
    Box(modifier = Modifier.fillMaxSize()) {

        NavHost(
            navController = navController,
            startDestination = "login" // the app always starts at the login page
        ) {

            // LOGIN
            composable("login") {
                LoginScreen(
                    viewModel = programmeViewModel,
                    onLoginSuccess = {
                        // pressing Back on Home does not return to Login
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true } //remove login from back stack
                            //pressing back wont return kat sini
                        }
                    },
                    onSignUpClick = {
                        navController.navigate("signup")
                    }
                )
            }

            // SIGN UP
            composable("signup") {
                SignUpScreen(
                    viewModel = programmeViewModel,

                    onBackClick = {
                        navController.popBackStack()
                    },

                    // New account is already logged in -> go straight to Home
                    // and clear Login + Sign Up from the back stack
                    onSignUpSuccess = {
                        navController.navigate("home") {
                            popUpTo(navController.graph.id) { inclusive = true }
                        }
                    },

                    onLoginClick = {
                        navController.popBackStack()
                    }
                )
            }

            // HOME
            composable("home") {
                HomeScreen(
                    viewModel = programmeViewModel,

                    onProgrammeClick = { id ->
                        navController.navigate("details/$id")
                    },

                    onExploreClick = {
                        navController.navigateTab("explore")
                    },

                    onAddClick = {
                        navController.navigate("addProgramme")
                    },

                    onAchievementsClick = {
                        navController.navigateTab("achievements")
                    },

                    onProfileClick = {
                        navController.navigateTab("profile")
                    }
                )
            }

            // EXPLORE
            composable("explore") {
                ExploreScreen(
                    viewModel = programmeViewModel,

                    onProgrammeClick = { id ->
                        navController.navigate("details/$id")
                    },

                    onHomeClick = {
                        navController.navigateTab("home")
                    },

                    onAddClick = {
                        navController.navigate("addProgramme")
                    },

                    onAchievementsClick = {
                        navController.navigateTab("achievements")
                    },

                    onProfileClick = {
                        navController.navigateTab("profile")
                    }
                )
            }

            // ADD PROGRAMME (admin only)
            composable("addProgramme") {
                if (programmeViewModel.isAdmin) {
                    AddProgrammeScreen(
                        viewModel = programmeViewModel,

                        onBackClick = {
                            navController.popBackStack()
                        },

                        // After adding, go back to Home so the admin sees the new programme
                        onSaved = {
                            navController.navigateTab("home")
                        }
                    )
                } else {
                    // Safety check: if a normal user somehow lands here, send them back
                    LaunchedEffect(Unit) {
                        navController.popBackStack()
                    }
                }
            }

            // ACHIEVEMENTS
            composable("achievements") {
                AchievementsScreen(
                    viewModel = programmeViewModel,

                    onProgrammeClick = { id ->
                        navController.navigate("details/$id")
                    },

                    onHomeClick = {
                        navController.navigateTab("home")
                    },

                    onExploreClick = {
                        navController.navigateTab("explore")
                    },

                    onAddClick = {
                        navController.navigate("addProgramme")
                    },

                    onProfileClick = {
                        navController.navigateTab("profile")
                    }
                )
            }

            // PROFILE
            composable("profile") {
                ProfileScreen(
                    viewModel = programmeViewModel,

                    onHomeClick = {
                        navController.navigateTab("home")
                    },

                    onExploreClick = {
                        navController.navigateTab("explore")
                    },

                    onAddClick = {
                        navController.navigate("addProgramme")
                    },

                    onAchievementsClick = {
                        navController.navigateTab("achievements")
                    },

                    onDonationHistoryClick = {
                        navController.navigate("donationHistory")
                    },

                    onSavedClick = {
                        navController.navigate("saved")
                    },

                    // Log out -> clear everything and go back to the login page
                    onLogoutClick = {
                        programmeViewModel.logout()
                        navController.navigate("login") {
                            popUpTo(navController.graph.id) { inclusive = true }
                        }
                    }
                )
            }

            // SAVED (opened from Profile)
            composable("saved") {
                SavedScreen(
                    viewModel = programmeViewModel,

                    onProgrammeClick = { id ->
                        navController.navigate("details/$id")
                    },

                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // PROGRAMME DETAILS
            // The programme id is passed inside the route, e.g. "details/3"
            composable(
                route = "details/{programmeId}",
                arguments = listOf(
                    navArgument("programmeId") {
                        type = NavType.IntType
                    }
                )
            ) { entry ->

                val id = entry.arguments?.getInt("programmeId") ?: 1

                val programme = programmeViewModel.getProgramme(id)

                if (programme != null) {
                    ProgrammeDetailsScreen(
                        programme = programme,
                        viewModel = programmeViewModel,

                        onBackClick = {
                            navController.popBackStack()
                        },

                        onDonateClick = {
                            navController.navigate("donate/$id")
                        }
                    )
                }
            }

            // DONATION SLIDER
            composable(
                route = "donate/{programmeId}",
                arguments = listOf(
                    navArgument("programmeId") {
                        type = NavType.IntType
                    }
                )
            ) { entry ->

                val id = entry.arguments?.getInt("programmeId") ?: 1

                val programme = programmeViewModel.getProgramme(id)

                if (programme != null) {
                    DonationScreen(
                        programme = programme,
                        viewModel = programmeViewModel,

                        onBackClick = {
                            navController.popBackStack()
                        },

                        // After confirming, jump straight to Donation History.
                        // popUpTo("home") removes Details + Donation from the back stack,
                        // so pressing Back from History goes to Home.
                        onDonationComplete = {
                            navController.navigate("donationHistory") {
                                popUpTo("home")
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }

            // DONATION HISTORY
            composable("donationHistory") {
                DonationHistoryScreen(
                    viewModel = programmeViewModel,

                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }

        // TOP NOTIFICATION (save / remove / donate / add programme)
        TopNotificationBanner(
            viewModel = programmeViewModel,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}
