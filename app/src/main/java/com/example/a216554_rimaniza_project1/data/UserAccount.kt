package com.example.a216554_rimaniza_project1.data

// One account in the app.
// username = what the person types to log in (e.g. "admin1") and what Profile shows
// role = "Admin" (can add programmes) or "User" (cannot)
data class UserAccount(
    val fullName: String,
    val username: String,
    //username can also be used to identify which account is currently logged in
    val password: String,
    val role: String //admin / user
)

/*val account = UserAccount(
    fullName = "Admin One",
    username = "admin1",
    password = "admin123",
    role = "Admin"
)*/