# KindFund – What changed (for VSR + Q&A)

Base = first project. Features from the second project were added on top.
Gradle files and Material Theme Builder files (ui/theme/Color.kt, Theme.kt, Type.kt) are NOT changed.
Only pictures from the first project are used.

## Login + Sign Up (screens/LoginScreen.kt, screens/SignUpScreen.kt)
- App starts at the Login page: Username + Password.
- Ready-made accounts (same password): admin1 (Admin) and user1 (User), password kindfund123.
- "Sign up" page: Full name, Username, Password, Confirm password, Admin or User.
  Checklist turns green (username available, at least 6 characters, passwords match);
  Create account only works when all are green. New account logs in straight away.
- Profile shows the username that logged in, e.g. "Hello, admin1".
- Each account has its OWN saved programmes, donation history and total donations.
  (Programme progress bars still add up donations from everyone, because that is the programme's total.)
- Admin accounts can add programmes. User accounts cannot (Add tab hidden).
- Log Out is at the bottom of My Profile.
- Accounts are kept while the app is open (no database), so they reset when the app is closed.

## Screens
1. Login – Admin / User
2. Home – Featured Programmes slider (3 posters, auto-moves every 4 s) + Recommended for You
3. Explore – search bar + emoji category boxes + programme cards with donation progress
4. Add Programme (admin only) – title, short description, fundraising goal, category
   (picture is picked automatically from the category)
5. Achievement – programmes that reached 100% of their goal
6. My Profile – "Hello, Admin" / "Hello, User", total donations, links
7. Saved Programmes (from Profile)
8. Donation History (from Profile, or straight after donating)
9. Programme Details – donation progress card
10. Donation – slider RM 10 to RM 1000, Card or Online Banking

## Programme card (screens/SharedComponents.kt -> ProgrammeCard)
- Tag on the top-right of the picture has the SAME colour as the progress bar.
- Colours: red <20%, orange <40%, yellow <60%, light green <80%, green 80%+.
- Category above the title, heart button beside the title, description, progress bar, View Programme button.
- Double tap the picture = save.

## Top notification (SharedComponents.kt -> TopNotificationBanner)
- Pops down from the top when the user saves / removes a programme, donates, or the admin adds a programme.
- Hides itself after 2.5 seconds.

## Bottom navigation
- Home | Explore | Add (admin only) | Achievement | Profile
- Icons are drawn in ui/icons/KindFundIcons.kt (no extra Gradle library needed).
- Trophy is a plain outline icon, same colour as the other icons.

## ViewModel (viewmodel/ProgrammeViewModel.kt)
- currentRole / isAdmin / login() / logout()
- programmes list (10 sample programmes, 2 per category)
- getRaisedFor(id) = money already raised + user donations -> progress bar
- getProgress(), isCompleted(), getRemaining()
- addProgramme(), addDonation(paymentMethod), toggleSaved()
- showNotification() for the top banner

## Demo flow for video
Sign up as "user2" -> Home (slider moves) -> heart a programme (notification) -> View Programme
-> Donate (slide to RM 200, choose Online Banking) -> Confirm -> Donation History
-> Back to Home (progress bar + tag colour updated).
Log Out -> log in as user1 -> Saved and History are empty (separate account)
-> Log Out -> log in as admin1 -> Profile says "Hello, admin1" -> Add tab appears -> add a programme -> shows at top of Home.

## Easy live-edit examples
- Change slider range: DonationScreen valueRange = 10f..1000f
- Change demo password: ProgrammeViewModel demoPassword
- Change slider speed: HomeScreen delay(4000)
- Add a route: add composable(...) in NavHost (navigation/Navigation.kt)

## SDG Problem Statement (SDG 1 No Poverty / SDG 2 Zero Hunger)
Many low-income families in Malaysia struggle to get food, clothing and basic
needs, while willing donors lack a simple way to find aid programmes and see
the impact of their giving. KindFund lets users browse and save community
programmes, donate, track each programme's fundraising progress, and lets
admins add new programmes, encouraging more transparent and active community support.

## Note
- conflict.jpg was resized from 3841x2880 to 1600x1200 (same picture) so the app does not run out of memory.
