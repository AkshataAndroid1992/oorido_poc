# Oorido POC - Transfer Status App

A modern Android application demonstrating a mobile money transfer status tracking system with dynamic stage management.

## 🎯 Features

### Screen 1: Country Selection
- 🌍 List of 15+ countries organized into categories:
  - **Home**: Philippines
  - **Frequently Used**: Algeria, Argentina, Australia, Brazil
  - **Rest of World**: Canada, France, Japan, Germany, India, Mexico, Spain, UK, USA, Thailand
- 🔍 Real-time search functionality
- 🚩 Country flag emojis for visual reference
- Smooth navigation to status screen

### Screen 2: Transfer Status (Dynamic)
Two distinct scenarios demonstrating different transfer workflows:

#### **Scenario 1: Normal Flow**
```
Started (28 Apr, 8:01 AM)
↓
Available for pickup (28 Apr, 8:01 AM)
↓
Picked up (Pending)
```
- Shows successful transfer submission
- Displays beneficiary pickup information
- Timeline visualization with status indicators

#### **Scenario 2: On Hold with Action Required**
```
Started (Completed)
↓
On Hold (CURRENT - Blue Button "Add Information")
↓
Available for pickup (Pending)
↓
Picked up (Pending)
```

When user clicks **"Add Information"**:
- ✅ Snackbar message: "Information submitted successfully!"
- Timeline updates dynamically
- Button state changes from actionable to disabled
- New stage appears in the timeline

## 🏗️ Architecture

MVVM with Dependency Injection and Reactive Programming

## 🛠️ Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin |
| UI Framework | Material Components |
| Layout | XML |
| Architecture | MVVM |
| Dependency Injection | Dagger 2 |
| Reactive Programming | Kotlin Flow & StateFlow |
| Navigation | Android Navigation Component |
| Target SDK | 34 (Latest) |
| Min SDK | 24 |

## 📚 Key Dependencies

- androidx.core:core-ktx:1.12.0
- androidx.lifecycle:lifecycle-runtime-ktx:2.7.0
- org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3
- com.google.dagger:dagger:2.50
- com.google.android.material:material:1.11.0

## 🚀 Getting Started

### Prerequisites
- Android Studio (Electric Eel or later)
- JDK 11 or higher
- Android SDK 34
- Gradle 8.0+

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/AkshataAndroid1992/oorido_poc.git
   cd oorido_poc
   ```

2. **Open in Android Studio**
   - File → Open → Select the project directory

3. **Sync Gradle**
   - Android Studio will automatically prompt to sync
   - Or: Build → Make Project

4. **Run the app**
   - Click Run button or press Shift + F10
   - Select an emulator (API 24+) or physical device

## 💡 Key Implementation Details

### Flow & StateFlow Usage
```kotlin
// Repository emits data via Flow
fun getCountries(): Flow<List<Country>> = flowOf(countryList)

// ViewModel collects and exposes as StateFlow
private val _countries = MutableStateFlow<List<Country>>(emptyList())
val countries: StateFlow<List<Country>> = _countries.asStateFlow()

// Fragment observes StateFlow
lifecycleScope.launch {
    viewModel.countries.collect { countries ->
        adapter.submitList(countries)
    }
}
```

### Dagger 2 Injection
```kotlin
@Module
class RepositoryModule {
    @Singleton
    @Provides
    fun provideCountryRepository(): CountryRepository {
        return CountryRepository()
    }
}
```

## 📱 UI Preview

### Country Selection Screen
- Header with back button
- Search bar with icon
- Categorized country list
- Clickable items with ripple effect
- Flag emojis and country names

### Status Screen
- Two action buttons (Normal / On Hold)
- Dynamic timeline with stages
- Each stage shows:
  - Colored indicator (Blue/Gold/Gray)
  - Stage name
  - Timestamp (dd MMM, hh:mm a)
  - Description text
  - Connecting lines
- Less Details toggle button

## 🧪 Testing Scenarios

**Scenario 1: Normal Transfer**
1. Open app → Select any country
2. Click "Normal" button
3. Observe 3-stage timeline
4. See transfer submitted message

**Scenario 2: On Hold with Action**
1. Open app → Select any country
2. Click "On Hold" button
3. Observe 4-stage timeline with blue "Add Information" button
4. Click "Add Information"
5. See snackbar confirmation
6. Observe timeline expand to 5 stages
7. Notice button becomes disabled "Submitted"
8. See new "Under Review" stage

**Scenario 3: Search Countries**
1. Open app
2. Type in search field (e.g., "phil", "can")
3. List filters in real-time
4. Clear search to see all countries

## 📊 Data Models

### Country
```kotlin
data class Country(
    val id: Int,
    val name: String,
    val flagEmoji: String,
    val category: CountryCategory
)
```

### Stage
```kotlin
data class Stage(
    val id: Int,
    val name: String,
    val status: StageStatus,
    val timestamp: LocalDateTime,
    val description: String?,
    val isActionable: Boolean = false,
    val actionText: String? = null,
    val subtext: String? = null
)
```

## 📝 Dummy Data

The app comes pre-loaded with:
- **15 Countries** with flags and categories
- **3 Transfer Scenarios**:
  - Normal (3 stages)
  - On Hold (4 stages, with action button)
  - Submitted (5 stages, after action)
- **Realistic timestamps** formatted as "28 Apr, 8:01 AM"
- **Descriptive messages** for each stage

## 🎨 Color Scheme

| Color | Hex | Usage |
|-------|-----|-------|
| Primary Blue | #1E40AF | Main indicator, completed status |
| Dark Navy | #1E3A8A | Action buttons |
| Gold | #D4AF37 | Current stage indicator |
| Light Gray | #F3F4F6 | Background, search bar |
| Secondary Gray | #8B9DB6 | Text, subtexts |
| Light Secondary Gray | #D1D9E6 | Pending indicator, dividers |

## 📂 Project Structure

```
oorido_poc/
├── app/
│   ├── src/main/
│   │   ├── kotlin/com/akshata/oorido/
│   │   │   ├── di/
│   │   │   ├── data/
│   │   │   └── ui/
│   │   └── res/
│   │       ├── layout/
│   │       ├── drawable/
│   │       ├── navigation/
│   │       └── values/
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 🔄 State Management

- **CountryViewModel**: Manages country list and search state
- **StatusViewModel**: Manages transfer status and scenario transitions
- Both use StateFlow for reactive UI updates
- Snackbar messages emitted through dedicated Flow

## ✨ Highlights

✅ **Kotlin** - Modern language
✅ **Dagger 2** - Dependency injection
✅ **Kotlin Flow** - Reactive data streams
✅ **MVVM** - Clean architecture
✅ **Material Design** - Professional UI
✅ **XML Layouts** - Flexible and responsive
✅ **Navigation Component** - Fragment transitions
✅ **StateFlow** - Real-time state updates
✅ **RecyclerView** - Efficient list rendering
✅ **Snackbar** - User feedback
✅ **Latest SDK** - Target API 34

## 📞 Support

For issues or questions:
1. Check the README thoroughly
2. Review the code comments
3. Create an issue in GitHub

## 📄 License

MIT License - Feel free to use this POC for reference

---

**Last Updated**: 2024
**Version**: 1.0
**Status**: ✅ Complete & Ready for Use
