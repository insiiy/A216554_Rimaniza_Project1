package com.example.a216554_rimaniza_project1.data
//stores donation history

// One donation made by a user. id is the time it was made (milliseconds).
// username = who made the donation, so each account only sees its own history
// paymentMethod = "Card" or "Online Banking"
data class DonationRecord(
    val id: Long = System.currentTimeMillis(), //automatically gets the current time in milliseconds
    val username: String,
    val programmeId: Int,
    val programmeTitle: String,
    val amount: Int,
    val paymentMethod: String = "Card" //if we create a donation record without specifying the payment method, it will automatically use Card
)

/*val donation = DonationRecord(
    username = "Bella",
    programmeId = 1,
    programmeTitle = "Food Aid Programme",
    amount = 50,
    paymentMethod = "Online Banking"
)*/