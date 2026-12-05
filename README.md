# CSC 402 Lab Tasks

- **Name:** Elaf Hassan Al-Nutayf
- **Student ID:** 2240005931
- **Section:** 01

Android application development exercises using Kotlin and Jetpack Compose, alongside the StudyPlanner semester application.

## Labs

Each lab folder contains its source code, report, and screenshots.

### Lab 02

Jetpack Compose fundamentals, including layouts, state, lists, and state hoisting. Exercises cover displaying content, handling user input, and updating the interface through state changes.

### Lab 03

Jetpack Compose layouts, modifiers, Material Design 3, and theming. Exercises include organizing screens with `Scaffold`, displaying lists with `LazyColumn`, and creating composable previews.

### Lab 04

Activities, launcher configuration, immutable UI state, stateless composables, previews, and state hoisting. The check-in exercise compares state updates using `copy()` with an intentional frozen-state experiment.

### Lab 05

Implicit intents for opening a website, launching the dialer, and sharing text. Type-safe navigation connects Home, Course List, and Course Detail, with argument passing and error-handling experiments.

### Lab 07

The Course Feedback app embeds an Android `RatingBar` in Compose using `AndroidView`. Users can rate CSC 402 in half-star steps and reset the rating. Logcat traces show when `factory` creates the view and when `update` synchronizes it with Compose state. A rotation experiment compares `remember` and `rememberSaveable`. The Campus News screen displays the university website in a `WebView`.

## Semester App – StudyPlanner

### Part 1: Home Screen and State

A home screen built with `PlannerUiState`, a stateless `PlannerHomeScreen`, and two previews. `PlannerHomeRoute` manages completed-task updates using `copy()`, with Material Design 3 and a single launcher Activity.

### Part 2: Task Navigation and Sharing

Task navigation using serializable routes and title arguments. Includes a stateless detail screen, Back navigation, text sharing through the Android Sharesheet, and two detail previews.

### Part 4: Task List and Reusable Task Rows

The home screen displays five study tasks using a reusable `TaskItem`. Tapping a checkbox updates the completed-task count, while tapping the row opens task details using the task ID. A custom `listSaver` preserves completed-task IDs across rotation. Compose previews show the checked and unchecked rows and the full five-task list.

### Lecture 10 – Saving Tasks with Room

The Today screen saves study tasks in a local Room database. Users can add a task, mark it as done, and reopen the app with their tasks and checkmarks still in place. The **Clear done** button removes completed tasks and keeps unfinished tasks in their original order. `TodayViewModel` observes a `Flow` from `TaskRepository`, so the list updates whenever the database changes.

### Lecture 12 – Focus Banner and Daily Reminder

The Today screen shows a focus banner when airplane mode is on and a charging banner when the device is plugged in. WorkManager schedules a daily reminder when the battery is not low. The worker counts unfinished tasks in Room and sends a notification only if at least one task remains. The **Remind me** button schedules a one-time reminder with a 10-second delay so the feature can be tested after closing the app.



