# Dairy App

Dairy App is an Android application that allows users to create, view, and manage diary entries. Users can add text entries, attach images, and view their diary entries in a list format.

## Features

- Add new diary entries with text and images
- View a list of diary entries
- Edit and delete existing diary entries
- Save user settings
- Dynamic background image on the main screen

## Screenshots
<p>
<img alt="Main Screen" src="assets/home.png" height="300">
<img alt="Add Entry" src="assets/edit_diary.png" height="300">
<img alt="View Diaries" src="assets/view_diaries.png" height="300">
</p>

## Installation

1. Clone the repository:
    ```sh
    git clone https://github.com/Ramith-Gunawardana/DairyApp.git
    ```
2. Open the project in Android Studio.
3. Build and run the project on an Android device or emulator.


# Step-by-Step Android Studio Guide: Run Your Project on Emulator or USB Device
1. Open Android Studio and Import Your Project
 Launch Android Studio.
    Select Open or Open an existing project.
    Navigate to your project folder, e.g., DairyApp-master Application, and open it.
    Wait for Gradle sync to finish (you'll see a progress bar at the bottom).

2. Check SDK & Build Settings
    Go to File > Project Structure > SDK Location:
    Make sure Android SDK path is correctly set.
    Open your module's build.gradle or build.gradle.kts and check:
    compileSdk version (e.g., 33 or 34).
    minSdk version (should be compatible with your emulator/device).
    targetSdk version.
    If you changed these, sync Gradle again (prompt will show or use the toolbar button).

3. Set Up an Android Virtual Device (AVD) (Emulator)
    Go to Tools > Device Manager (or AVD Manager).
    Click Create Device.
    Select a device profile (e.g., Pixel 4).
    Choose a system image (preferably with Google APIs, e.g., Android 13.0 API 33).
    Click Finish and wait for the AVD to be created.
    Start the emulator by clicking the green play button in the Device Manager.

4. Connect Your Physical Android Device via USB (Optional)
    On your Android phone, go to Settings > About Phone > Tap Build Number 7 times to enable Developer Options.
    Go to Settings > Developer Options and enable:
    USB Debugging.
    Connect your phone to your PC with a USB cable.
    If prompted on your phone, allow USB debugging access.
    Verify connection by running this command in your terminal/command prompt:

    adb devices
    Your device should show up with a device ID.

5. Build and Run Your Project
    In Android Studio, select the Run > Run 'app' or click the green Run button in the toolbar.
    In the Select Deployment Target dialog:
    Choose your running emulator OR your connected physical device.
    Click OK.
    Android Studio will build the APK and install it on the selected device.
    You should see your app launching on the emulator or phone.

6. Troubleshooting
    If app not showing on device or emulator:
    Make sure the app installed correctly (adb shell pm list packages | findstr dairyapp).
    Use adb logcat to check for runtime errors.
    If device not detected:
    Confirm USB drivers are installed (especially on Windows).
    Try reconnecting the cable or using a different port.
    Gradle/Build Errors:
    Read error messages carefully.
    Fix SDK version mismatches or missing dependencies.
    Sync Gradle again if needed.

    Bonus: Useful adb commands
    List connected devices:

    adb devices
    Install APK manually:

    adb install -r path/to/app-debug.apk
    Launch app activity:

    adb shell am start -n com.example.dairyapp/.MainActivity