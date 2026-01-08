# TechHive Studio - Android App

A modern, premium Android application built with Java and Material Design 3, featuring a dark theme with neon blue-purple accents.

## Features

- **Home Screen**: Hero section with "Building Scalable Software. Designing Digital Excellence." headline, services grid, stats section, and CTA banner
- **Engineers Screen**: Grid-based engineer cards with filtering by category (Frontend, Backend, Fullstack, DevOps, Designer)
- **Engineer Profile**: Detailed view with bio, skills, and project contributions
- **Portfolio Screen**: Case-study style project cards with problem/solution/outcome sections

## Tech Stack

- Java (Android SDK 34)
- Material Design 3
- RecyclerView with custom adapters
- BottomNavigationView
- ViewBinding

## Project Structure

```
app/
├── src/main/
│   ├── java/com/techhivestudio/app/
│   │   ├── MainActivity.java           # Main activity with navigation
│   │   ├── adapter/                     # RecyclerView adapters
│   │   │   ├── EngineerAdapter.java
│   │   │   ├── ProjectAdapter.java
│   │   │   └── ServiceAdapter.java
│   │   ├── data/
│   │   │   └── DataRepository.java      # Dummy data (SQLite-ready)
│   │   ├── model/                       # Data models
│   │   │   ├── Engineer.java
│   │   │   ├── Project.java
│   │   │   └── Service.java
│   │   └── ui/
│   │       ├── engineers/
│   │       │   ├── EngineersFragment.java
│   │       │   └── EngineerProfileActivity.java
│   │       ├── home/
│   │       │   └── HomeFragment.java
│   │       └── portfolio/
│   │           └── PortfolioFragment.java
│   └── res/
│       ├── drawable/                    # Vector icons, backgrounds
│       ├── layout/                      # XML layouts
│       ├── menu/                        # Navigation menu
│       └── values/                      # Colors, themes, strings, dimens
└── build.gradle
```

## Getting Started

1. Open the project in Android Studio
2. Sync Gradle files
3. Run on emulator or device (API 24+)

## Design System

- **Colors**: Dark background (#0F172A), Neon Blue (#6366F1), Neon Purple (#8B5CF6)
- **Cards**: Rounded corners (16dp), subtle borders, elevation shadows
- **Typography**: Material 3 type scale with custom styles
- **Animations**: Fade transitions between fragments

## Data Handling

The `DataRepository` class provides static dummy data that can be easily replaced with SQLite or Room database integration:

```java
// Get all engineers
List<Engineer> engineers = DataRepository.getInstance().getAllEngineers();

// Filter by category
List<Engineer> frontend = DataRepository.getInstance().getEngineersByCategory("Frontend");
```

## License

MIT License
