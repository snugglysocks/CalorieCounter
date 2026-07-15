# Calorie Counter App Implementation Plan

This plan outlines the creation of a comprehensive calorie counting and weight tracking application using Jetpack Compose and Room.

## User Review Required

- **Graph Implementation**: I will use a custom `Canvas` to draw the weight graph to keep dependencies minimal. Does this meet your expectations for the weight graph?
- **Date Handling**: I will use `LocalDate` (desugared if necessary, but targeting API 36 so it's native) for day-granularity storage.
- **Unit Conversion**: For weight (lbs/kg), should we automatically convert if the user changes their preferred unit in the profile, or just store the value with the unit? I plan to store the unit with each entry to preserve historical accuracy.

## Proposed Changes

### Build Configuration

#### [libs.versions.toml](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/gradle/libs.versions.toml)
- Add Compose, Room, and Navigation dependencies.

#### [app/build.gradle.kts](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/build.gradle.kts)
- Apply `kotlin-compose` and `room` plugins.
- Add implementation dependencies for Room, Compose, and Navigation.

---

### Data Layer

#### [NEW] [MealEntry.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/data/MealEntry.kt)
- Room Entity: `id`, `date`, `mealType` (Enum: Breakfast, Lunch, Dinner, Snack), `calories`.

#### [NEW] [WeightEntry.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/data/WeightEntry.kt)
- Room Entity: `date` (Primary Key), `weight`, `unit`.

#### [NEW] [UserProfile.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/data/UserProfile.kt)
- Room Entity: Single row for user settings (Target calories, height, starting weight).

#### [NEW] [CalorieDao.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/data/CalorieDao.kt)
- CRUD operations for Meal and Weight entries.

#### [NEW] [AppDatabase.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/data/AppDatabase.kt)
- Room Database definition.

---

### UI Layer

#### [NEW] [MainActivity.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/MainActivity.kt)
- Setup Navigation and `Scaffold`.

#### [NEW] [MainScreen.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/ui/MainScreen.kt)
- Display today's running total vs goal.
- Add entry form (Meal selection + Calories).
- Daily weight entry.
- "About" button to open dialog.

#### [NEW] [HistoryScreen.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/ui/HistoryScreen.kt)
- List of daily calorie totals.
- Detail view to edit/delete individual entries.

#### [NEW] [WeightGraphScreen.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/ui/WeightGraphScreen.kt)
- Custom Canvas line chart for weight history.

#### [NEW] [ProfileScreen.kt](file:///C:/Users/mungler/AndroidStudioProjects/CalorieCounter/app/src/main/java/com/example/caloriecounter/ui/ProfileScreen.kt)
- Form for personal details (Target intake, Height, Starting weight).

---

## Verification Plan

### Automated Tests
- I'll run `gradle_build` to ensure compilation.
- I'll write a simple Room DAO test to verify data persistence if requested, otherwise I will rely on manual verification via the app.

### Manual Verification
1. **Entry Creation**: Add multiple meals and verify the running total on the main screen updates.
2. **Weight Tracking**: Add weight for the day and check if it updates on the main screen.
3. **History Navigation**: Go to History tab, see past entries, and try editing one.
4. **Graph Verification**: Add weight entries for several days and verify the graph reflects the trend.
5. **Profile Persistence**: Update target calories and verify the main screen's progress bar goal changes.
6. **About Dialog**: Click "About" and verify the dialog looks similar to Interval Master.
