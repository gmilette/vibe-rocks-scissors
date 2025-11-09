# Vibe Rocks Scissors 🎮

A fun twist on the classic Rock, Paper, Scissors game! In this Android game, "Vibe" replaces "Paper" for a fresh take on the timeless game.

## Game Rules 📜

The game follows these simple rules:

- ✨ **Vibe covers Rock** 🪨
- 🪨 **Rock crushes Scissors** ✂️
- ✂️ **Scissors cut Vibe** ✨

## Features ✨

- 🎨 **Modern UI** - Built with Jetpack Compose for a smooth, responsive experience
- 🤖 **AI Opponent** - Play against a randomized AI opponent
- 📊 **Score Tracking** - Keep track of wins, losses, and draws
- 🎭 **Animations** - Smooth animations and visual feedback
- 🎯 **Material Design 3** - Beautiful UI following Google's latest design guidelines
- 🎨 **Color-Coded Moves** - Each move has its own distinct color:
  - Purple for Vibe
  - Brown for Rock
  - Pink for Scissors

## Technology Stack 🛠️

- **Kotlin** - Modern, concise programming language
- **Jetpack Compose** - Declarative UI framework
- **Material Design 3** - Latest Material Design components
- **MVVM Architecture** - Clean separation of concerns
- **ViewModel** - Lifecycle-aware state management

## Project Structure 📁

```
app/
├── src/main/
│   ├── java/com/vibegame/rocksscissors/
│   │   ├── model/
│   │   │   ├── GameMove.kt       # Move enum (Vibe, Rock, Scissors)
│   │   │   ├── GameResult.kt     # Result enum (Win, Lose, Draw)
│   │   │   └── GameState.kt      # Game state data class
│   │   ├── viewmodel/
│   │   │   └── GameViewModel.kt  # Game logic and state management
│   │   ├── ui/
│   │   │   ├── GameScreen.kt     # Main game UI
│   │   │   └── theme/            # Theme and styling
│   │   └── MainActivity.kt       # Entry point
│   └── res/
│       ├── values/
│       │   ├── strings.xml       # String resources
│       │   ├── colors.xml        # Color resources
│       │   └── themes.xml        # App themes
│       └── mipmap/               # App icons
└── build.gradle.kts              # Build configuration
```

## Setup Instructions 🚀

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 8 or higher
- Android SDK with minimum API 24 (Android 7.0)

### Building the Project

1. **Clone the repository:**
   ```bash
   git clone https://github.com/gmilette/vibe-rocks-scissors.git
   cd vibe-rocks-scissors
   ```

2. **Open in Android Studio:**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned repository
   - Wait for Gradle sync to complete

3. **Build the project:**
   ```bash
   ./gradlew build
   ```

4. **Run on an emulator or device:**
   - Connect an Android device via USB (with USB debugging enabled) or start an Android emulator
   - Click the "Run" button in Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

### Building an APK

To build a debug APK:
```bash
./gradlew assembleDebug
```

The APK will be generated at: `app/build/outputs/apk/debug/app-debug.apk`

To build a release APK (requires signing configuration):
```bash
./gradlew assembleRelease
```

## How to Play 🎮

1. **Launch the app** on your Android device
2. **Choose your move** by tapping one of the three buttons:
   - ✨ Vibe
   - 🪨 Rock
   - ✂️ Scissors
3. **See the result** - The AI will make its move and the winner is determined
4. **Play again** - Tap "Play Again" to start a new round
5. **Reset score** - Tap "Reset Score" to clear all scores and start fresh

## Game Screenshots 📸

The app features:
- A clean, modern interface with emoji representations
- Color-coded buttons for each move
- Animated result displays
- Score tracking at the top
- Easy-to-use controls

## Development Notes 💡

### Key Components

1. **GameMove Enum** (`model/GameMove.kt`)
   - Defines the three possible moves
   - Contains the game logic for determining which move beats another
   - Includes emoji and display name for each move

2. **GameViewModel** (`viewmodel/GameViewModel.kt`)
   - Manages game state
   - Handles user moves and AI responses
   - Tracks scores and determines winners

3. **GameScreen** (`ui/GameScreen.kt`)
   - Main UI component built with Compose
   - Displays moves, results, and scores
   - Includes animations and visual feedback

### Customization

You can easily customize the game by:
- Changing colors in `ui/theme/Color.kt`
- Modifying emojis in `model/GameMove.kt`
- Adjusting animations in `ui/GameScreen.kt`
- Adding new features like sound effects or haptic feedback

## Testing 🧪

The project includes support for:
- Unit tests (JUnit)
- Instrumented tests (Espresso)
- Compose UI tests

Run tests with:
```bash
./gradlew test           # Unit tests
./gradlew connectedCheck # Instrumented tests
```

## Contributing 🤝

Contributions are welcome! Feel free to:
- Report bugs
- Suggest new features
- Submit pull requests

## License 📄

This project is open source and available under the MIT License.

## Credits 👏

Created with ❤️ using:
- [Kotlin](https://kotlinlang.org/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)

---

Enjoy playing Vibe Rocks Scissors! 🎉
