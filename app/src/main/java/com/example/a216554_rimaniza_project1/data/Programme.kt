package com.example.a216554_rimaniza_project1.data
//stores programme information

// Helps organise programme information into one object.
// goal = how much money (RM) the programme wants to collect
// initialRaised = money the programme already had before the user opened the app
// (sample data, so the progress bars show different colours from the start)
data class Programme(
    val id: Int,
    val title: String,
    val category: String,
    val description: String,
    val details: String,
    val imageRes: Int, //stores the ID of the image used for the programme
    //use Int because Android identifies images in the drawable folder using resource IDs
    val goal: Int = 1000, //default value is RM1000
    val initialRaised: Int = 0 //default value is 0
)

/*val programme = Programme(
    id = 1,
    title = "Food Aid Programme",
    category = "Food",
    description = "Help families who need food assistance.",
    details = "This programme provides food supplies to families facing financial difficulties.",
    imageRes = R.drawable.food_aid,
    goal = 1000,
    initialRaised = 300
)*/