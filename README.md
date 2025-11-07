# Kotlin Workout Calculator

## Overview

The **Kotlin Workout Calculator** is an Android application designed to assist users in calculating various workout metrics and tracking fitness progress. Developed using Kotlin and modern Android development tools, this app provides a simple and intuitive interface for performing essential calculations related to strength training and exercise routines.

## Features

- **Metric Calculations**: Compute workout-related values such as one-rep max, calorie burn estimates, and rep/set schemes.
- **User Interface**: Clean and responsive design for easy input and output of data.
- **Data Storage**: Local storage for saving workout history and preferences.
- **Customizable Inputs**: Flexible parameters to suit different workout types and user goals.

## Screenshots

### App Design
![App Design](screenshot/design.png)

### Sample Output 1
![Sample Output 1](screenshot/output1.png)

### Sample Output 2
![Sample Output 2](screenshot/output2.png)

## Installation

### Prerequisites
- Android Studio (version 4.0 or later recommended)
- Android SDK (API level 21 or higher)
- Kotlin plugin for Android Studio

### Steps
1. Clone the repository:
   ```
   git clone https://github.com/Colin-Stark/Kotlin_Workout-_Calculator.git
   ```
2. Open the project in Android Studio.
3. Sync the Gradle files to download dependencies.
4. Build the project and run it on an emulator or connected device.

### Command Line Build
- Build the debug APK:
  ```
  ./gradlew assembleDebug
  ```
- Run unit tests:
  ```
  ./gradlew test
  ```

## Usage

1. Open the app on your Android device.
2. Select the desired calculation type from the main menu.
3. Enter the required parameters (e.g., weight lifted, number of reps).
4. View the calculated results.
5. Optionally, save the results for future reference.

## Technologies Used

- **Programming Language**: Kotlin
- **Platform**: Android
- **Build System**: Gradle with Kotlin DSL
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI Framework**: Android XML layouts with View Binding
- **Database**: SQLite via Room persistence library

## Project Structure

- `app/src/main/java/`: Main source code
- `app/src/main/res/`: Resources (layouts, drawables, etc.)
- `app/build.gradle.kts`: App-level build configuration
- `build.gradle.kts`: Project-level build configuration

## Contributing

Contributions are welcome. Please fork the repository and submit a pull request with your improvements.

## License

This project is licensed under the MIT License. See the LICENSE file for more details.

## Contact

For questions or feedback, please create an issue on the GitHub repository.