package com.example.a216554_rimaniza_project1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a216554_rimaniza_project1.R
import com.example.a216554_rimaniza_project1.data.Programme
import com.example.a216554_rimaniza_project1.data.DonationRecord
import com.example.a216554_rimaniza_project1.data.UserAccount

// ViewModel is the "brain" of the app.
// Every screen reads its data from here, so when something changes
// (a new donation, a saved programme, a new programme), all screens update together.
class ProgrammeViewModel : ViewModel() {

    // ---------------------------------------------------------------
    // ACCOUNTS, LOGIN AND SIGN UP
    // ---------------------------------------------------------------

    // Demo accounts that already exist when the app opens.
    // creates two accounts that are already available when the app starts
    val demoPassword = "kindfund123"

    var accounts by mutableStateOf(
        listOf(
            UserAccount("KindFund Admin", "admin1", demoPassword, "Admin"),
            UserAccount("KindFund User", "user1", demoPassword, "User")
        )
    )
        private set

    // Stores the account that is currently logged in
    var currentUser by mutableStateOf<UserAccount?>(null)
        private set

    // Username shown on Profile, e.g. "admin1". Empty when logged out.
    // Gets the username of the currently logged-in user
    val currentUsername: String
        get() = currentUser?.username ?: ""

    // "Admin" or "User"
    // Gets the role of the current use
    val currentRole: String
        get() = currentUser?.role ?: ""

    // Checks whether the current user is an Admin.
    val isAdmin: Boolean
        get() = currentRole == "Admin"

    // searches for an account using its username
    private fun findAccount(username: String): UserAccount? {
        return accounts.find { it.username.equals(username.trim(), ignoreCase = true) }
    }

    // Used by the Sign Up page to warn early if a username is already used
    fun isUsernameTaken(username: String): Boolean {
        return findAccount(username) != null
    }

    // LOG IN
    // Returns null when it worked, or an error message to show under the password box.
    fun login(username: String, password: String): String? {
        val account = findAccount(username)
            ?: return "No account found for \"${username.trim()}\". Please sign up first."

        // Checks whether the entered password is different from the stored password.
        if (account.password != password) {
            return "Wrong password. Please try again."
        }

        // Stores the account as the current logged-in user.
        currentUser = account
        return null //here is no error and the login is successful.
    }

    // SIGN UP
    // Creates a new account and logs the person in straight away.
    // Returns null when it worked, or an error message.
    fun signUp(fullName: String, username: String, password: String, role: String): String? {
        val cleanUsername = username.trim()

        if (cleanUsername.isEmpty()) return "Please enter a username."
        if (cleanUsername.contains(" ")) return "Username cannot have spaces."
        if (isUsernameTaken(cleanUsername)) return "Username \"$cleanUsername\" is already taken."
        if (password.length < 6) return "Password needs at least 6 characters."

        val newAccount = UserAccount(
            fullName = fullName.trim(),
            username = cleanUsername,
            password = password,
            role = role
        )

        accounts = accounts + newAccount //Adds the new account to the existing account list
        currentUser = newAccount //After successful registration, the user is automatically logged in.
        showNotification("Welcome to KindFund, $cleanUsername!")
        return null
    }

    // Log out -> forget who is logged in. Their saved list and donations stay
    // stored under their username, so they come back when they log in again.
    fun logout() {
        currentUser = null

        // Clear the Explore search so the next person starts fresh
        searchText = ""
        selectedCategory = "All"
    }

    // ---------------------------------------------------------------
    // TOP NOTIFICATION (pops down from the top of the screen)
    // ---------------------------------------------------------------

    // The message that is currently showing. null = nothing showing.
    var notificationMessage by mutableStateOf<String?>(null)
        private set

    // Goes up by 1 every time we show a message. This lets the banner restart its
    // timer even if the same message is shown twice in a row (e.g. save, unsave, save).
    var notificationCount by mutableIntStateOf(0) // Counts how many times a notification is displayed.
        private set

    fun showNotification(message: String) {
        notificationMessage = message
        notificationCount++ //1. Increases the notification count by one.
    }

    // clearkan noti
    fun clearNotification() {
        notificationMessage = null
    }

    // ---------------------------------------------------------------
    // PROGRAMMES
    // ---------------------------------------------------------------

    // Category options
    val categoryOptions = listOf(
        "Food Aid",
        "Clothing",
        "Community",
        "Climate Change",
        "Conflict"
    )

    // Programme list
    // Format: id, title, category, short description, long details, picture, goal (RM), money already raised (RM)
    var programmes by mutableStateOf(
        listOf(
            Programme(
                1,
                "Community Food Assistance",
                "Food Aid",
                "Discover food support for families in need.",
                "This programme provides food packs and meal assistance to families who need support.",
                R.drawable.communityfoodassist,
                1000,
                0
            ),
            Programme(
                2,
                "Healthy Meals for Families",
                "Food Aid",
                "Provide nutritious meals for low-income households.",
                "This programme delivers balanced meals and basic food supplies to families and senior citizens in the community.",
                R.drawable.food_aid_2,
                1100,
                330
            ),
            Programme(
                3,
                "Clothing Assistance",
                "Clothing",
                "Find clothing donations for individuals and families.",
                "This programme connects people with clothing donations, including everyday clothes and essential items.",
                R.drawable.clothing,
                1500,
                240
            ),
            Programme(
                4,
                "Warm Clothes for Children",
                "Clothing",
                "Help children get comfortable everyday clothing.",
                "This programme collects and distributes suitable clothing and school uniforms to children from families in need.",
                R.drawable.clothing2,
                900,
                450
            ),
            Programme(
                5,
                "Community Support",
                "Community",
                "Support community activities and people in need.",
                "This programme encourages community involvement and provides support through local activities and assistance.",
                R.drawable.community,
                1200,
                670
            ),
            Programme(
                6,
                "Neighbourhood Care Day",
                "Community",
                "Bring neighbours together through care and support.",
                "This programme funds local community activities, volunteer support and shared resources for the neighbourhood.",
                R.drawable.community2,
                1300,
                1300
            ),
            Programme(
                7,
                "Climate Change Support",
                "Climate Change",
                "Learn about environmental support initiatives.",
                "This programme supports environmental awareness and community initiatives related to climate change.",
                R.drawable.climatechange,
                1800,
                1120
            ),
            Programme(
                8,
                "Greener Neighbourhoods",
                "Climate Change",
                "Help make local neighbourhoods cleaner and greener.",
                "This programme supports community clean-ups, tree planting and recycling activities.",
                R.drawable.climatechange2,
                1400,
                300
            ),
            Programme(
                9,
                "Conflict Relief Assistance",
                "Conflict",
                "Find information about humanitarian relief.",
                "This programme shares information about humanitarian assistance for communities affected by conflict.",
                R.drawable.conflict,
                2500,
                380
            ),
            Programme(
                10,
                "Emergency Shelter Support",
                "Conflict",
                "Give displaced families a safe place to stay.",
                "This programme provides temporary shelter, blankets and basic supplies for families who lost their homes.",
                R.drawable.conflict2,
                2200,
                1850
            )
        )
    )
        private set

    // Search (used on the Explore page)
    var searchText by mutableStateOf("") //Stores the text entered by the user in the Explore search bar.
        private set

    // Selected category (used on the Explore page)
    var selectedCategory by mutableStateOf("All") //Stores the category selected by the user.
        private set

    // SAVED PROGRAMMES (separate for every account)
    // Example: { "admin1" -> {1, 3},  "user1" -> {5} }
    private var savedByUser by mutableStateOf(mapOf<String, Set<Int>>())
    //use a Map to connect each username with their saved programme IDs.
    /*{
        "admin1" -> {1, 3},
        "user1" -> {5}
    }*/

    // Gets the saved programme IDs belonging to the currently logged-in user
    val savedIds: Set<Int>
        get() = savedByUser[currentUsername] ?: emptySet()

    // DONATIONS
    /* allDonations = every donation from every account (used for the progress bars,
    because a programme's total includes money from everyone)*/
    private var allDonations by mutableStateOf(listOf<DonationRecord>())

    // donations = only the logged-in account's donations (used for History + Profile)
    //Gets only the donations made by the currently logged-in user.
    val donations: List<DonationRecord>
        get() = allDonations.filter { it.username == currentUsername }


    // Update search text
    fun updateSearch(text: String) {
        searchText = text
    }

    // Select category - Updates the category selected by the user.
    fun selectCategory(category: String) {
        selectedCategory = category
    }

    // Toggle saved programme
    // After saving / removing we also pop a notification at the top of the screen.
    fun toggleSaved(id: Int) {
        val title = getProgramme(id)?.title ?: "Programme"

        // Only change the list that belongs to the logged-in username
        if (id in savedIds) {
            savedByUser = savedByUser + (currentUsername to (savedIds - id))
            showNotification("Removed \"$title\" from saved")
        } else {
            savedByUser = savedByUser + (currentUsername to (savedIds + id))
            showNotification("Saved \"$title\" ♥")
        }
    }

    // Checks whether a programme is saved. - Returns true if saved and false if not saved.
    fun isSaved(id: Int): Boolean {
        return id in savedIds
    }

    // Get programme by ID
    fun getProgramme(id: Int): Programme? {
        return programmes.find { it.id == id }
    }

    // Filter programmes (for Explore)
    // A programme shows up only if it matches the search text AND the category,
    // and it is not finished yet (finished ones move to the Achievement page).
    fun getFilteredProgrammes(): List<Programme> {
        return programmes.filter { programme ->

            val matchesSearch =
                programme.title.contains(searchText, ignoreCase = true) ||
                        programme.category.contains(searchText, ignoreCase = true) ||
                        programme.description.contains(searchText, ignoreCase = true)

            val matchesCategory =
                selectedCategory == "All" ||
                        programme.category == selectedCategory

            matchesSearch && matchesCategory && !isCompleted(programme)
        }
    }

    // Returns only the programmes saved by the current user.
    fun getSavedProgrammes(): List<Programme> {
        return programmes.filter { it.id in savedIds }
    }

    // Programmes that still need money (shown on Home)
    // Returns programmes that have not reached their donation goals.
    fun getActiveProgrammes(): List<Programme> {
        return programmes.filterNot { isCompleted(it) }
    }

    // Programmes that reached their goal (shown on Achievement)
    // Returns programmes that have reached their donation goals.
    fun getCompletedProgrammes(): List<Programme> {
        return programmes.filter { isCompleted(it) }
    }

    /*getSavedProgrammes()	    Gets saved programmes
      getActiveProgrammes()	    Gets unfinished programmes
      getCompletedProgrammes()	Gets completed programmes*/

    // ---------------------------------------------------------------
    // DONATION PROGRESS
    // ---------------------------------------------------------------

    // Money raised = what the programme already had + every donation made to it (by any account)
    fun getRaisedFor(programmeId: Int): Int {
        val startingAmount = getProgramme(programmeId)?.initialRaised ?: 0 // Gets the amount already collected before the app opens.
        val userDonations = allDonations // everyone's donations count towards the goal
            .filter { it.programmeId == programmeId }
            .sumOf { it.amount } // Adds all the donation amounts from the filtered list.
        /*Filters the donation list and keeps only donations made to that particular programme.
        We use allDonations, not donations
        This is because donations from all users must count towards the programme's total.*/
        return startingAmount + userDonations
    }

    // Progress as a number between 0.0 (empty) and 1.0 (full) for the progress bar
    // Calculates how much progress the programme has made towards its donation target.
    fun getProgress(programme: Programme): Float {
        //makes sure the goal is at least 1 to prevent division by zero
        val goal = programme.goal.coerceAtLeast(1) // avoid dividing by zero
        //converts the amount into a decimal number.
        return (getRaisedFor(programme.id).toFloat() / goal).coerceIn(0f, 1f)
        //limits the progress between 0 and 1.
    }
// FORMULA = total raised / goal

    // Checks whether the programme has reached its target.
    fun isCompleted(programme: Programme): Boolean {
        return getRaisedFor(programme.id) >= programme.goal
    }

    // Calculates how much money is still needed.
    fun getRemaining(programme: Programme): Int {
        return (programme.goal - getRaisedFor(programme.id)).coerceAtLeast(0)
        //coerceAtLeast(0) ensures the result cannot become negative.
    }

    // Total money raised by all completed programmes (for the Achievement page)
    fun getTotalCompletedFunds(): Int {
        return getCompletedProgrammes().sumOf { getRaisedFor(it.id) }
    }

    // ---------------------------------------------------------------
    // ADD PROGRAMME (admin only)
    // ---------------------------------------------------------------

    // Picks a normal picture that matches the category, so new programmes
    // automatically get a suitable image.
    private fun imageForCategory(category: String): Int {
        return when (category) {
            "Food Aid" -> R.drawable.communityfoodassist
            "Clothing" -> R.drawable.clothing
            "Climate Change" -> R.drawable.climatechange
            "Conflict" -> R.drawable.conflict
            else -> R.drawable.community
        }
    }

    // Add a new programme
    // receives four values from the Add Programme screen.
    fun addProgramme(
        title: String,
        category: String,
        description: String,
        goal: Int
    ) {
        val newProgramme = Programme( //creates a new Programme object
            id = (programmes.maxOfOrNull { it.id } ?: 0) + 1, //automatically generates the next programme ID.
            title = title,
            category = category,
            description = description,
            details = description,
            imageRes = imageForCategory(category),
            goal = goal
        )

        // New programme goes to the top of the list so the admin can see it straight away
        programmes = listOf(newProgramme) + programmes

        showNotification("New programme \"$title\" added")
    }

    // ---------------------------------------------------------------
    // DONATIONS
    // ---------------------------------------------------------------

    // Add a new donation
    fun addDonation(
        programmeId: Int,
        programmeTitle: String,
        amount: Int,
        paymentMethod: String
    ) {
        val newDonation = DonationRecord( //donation object using DonationRecord.kt
            username = currentUsername, // remember who donated
            programmeId = programmeId,
            programmeTitle = programmeTitle,
            amount = amount,
            paymentMethod = paymentMethod
        )

        // Adds the newest donation to the beginning of the donation list.
        allDonations = listOf(newDonation) + allDonations

        showNotification("Thank you! RM $amount donated via $paymentMethod")
    }

    // Total donated by the logged-in account only
    fun getTotalDonations(): Int {
        return donations.sumOf { it.amount }
    }

    // ---------------------------------------------------------------
    // DELETE PROGRAMME (admin only)
    // ---------------------------------------------------------------

    // Removes the programme from the list, so it disappears from Home, Explore,
    // Saved and Achievement straight away. Past donations stay in Donation History,
    // because each donation record keeps its own copy of the programme title.
    fun deleteProgramme(id: Int) {
        val title = getProgramme(id)?.title ?: "Programme"

        programmes = programmes.filter { it.id != id }

        // Also take it out of every account's saved list
        savedByUser = savedByUser.mapValues { (_, ids) -> ids - id }

        showNotification("Deleted \"$title\"")
    }
} // <-- the class ends HERE, after deleteProgramme