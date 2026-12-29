# KindFund (Project 1)

| | |
|---|---|
| Name | Insiya binti Juzar Ali |
| Matric No. | A216554 |
| Programme | Computer Science (Software) |
| Class | 3DIP-CS, Set 3 |
| Course | Mobile Programming (TK2323/TM2213) |
| Instructor | Dr. Rimaniza Zainal Abidin |
| SDG | SDG 1: No Poverty |

## About the app
KindFund is a donation app. Users can look for aid programmes, see how much money each one still needs, and donate.

## Problem
Families with low income need food, clothes and other basic things. Small groups want to help them but it is hard to reach donors. Donors also don't know where to look or how much is still needed.

## Why SDG 1
The app makes it easier for people to support programmes for families in need.

## Features
- Login and sign up, as Admin or User
- Home page with a poster slider and recommended programmes
- Search and filter programmes by category
- Donate RM 10 to RM 1000 using a slider, by card or online banking
- Progress bar that changes from red to green
- Save programmes and see donation history (separate for each account)
- Achievement page for programmes that reached the goal
- Admin can add and delete programmes

## Screens
Login, Sign Up, Home, Explore, Programme Details, Donation, Donation History, Saved, Achievement, Profile, Add Programme

## What I used
- Kotlin and Jetpack Compose
- Material 3
- Navigation Compose
- ViewModel

## How to run
1. Download or clone this repo
2. Open the folder in Android Studio
3. Wait for Gradle sync
4. Run on an emulator or phone (Android 7.0 and above)

Accounts for testing (password `kindfund123`):
- `admin1` for Admin
- `user1` for User

## Video
https://youtu.be/vHGpxEaapuA

## What I learned
I learned how to share data between screens using one ViewModel, and how to pass the programme id when opening the details page. The data is only in the ViewModel, so everything resets when the app closes. I fixed this in Project 2 using Room.

After the demo, my lecturer said users should not be able to choose Admin by themselves, and category should be a dropdown. I changed both in Project 2.

## Note
Payments are not real. I used Claude (Anthropic) to help with ideas, coding and checking errors.
