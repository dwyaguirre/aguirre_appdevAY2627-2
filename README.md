# Lab Activity 0: Android First Build

## Laboratory Discussion

Setting up the native Android Java development environment provided an opportunity to understand the requirements of Android application development. One of the challenges encountered was configuring the Android emulator on my personal computer. The emulator initially failed to launch because of a WHPX (Windows Hypervisor Platform) error. Although hardware virtualization was enabled through SVM Mode in the BIOS and the processor met the Hyper-V requirements, Windows did not recognize the required virtualization features.

To work around this issue, I decided to use my Infinix HOT 60 Pro as a physical testing device. I enabled Developer Options and USB Debugging, connected the phone to my computer through USB, and configured Android Studio Device Mirroring. This allowed me to run and preview the application directly on my phone instead of relying on the Android emulator.

Another important part of the setup was allowing Android Studio to configure the Gradle build system and download the necessary project dependencies. The initial project synchronization completed successfully, allowing me to build and run the Java application.

Through this activity, I gained a better understanding of the Android development environment, project structure, Gradle build system, and the role of the Android SDK. I also learned that Android applications can be tested using physical Android devices through USB Debugging when emulator virtualization is unavailable.

Overall, this activity helped me become familiar with Android Studio, Java-based Android development, application deployment, and the initial build process.

# Lab Activity 1: Android Studio Bootstrap & Activity Lifecycle

## Implementation

Lab Activity 1 focused on implementing an Android application using Java in Android Studio and understanding the Activity lifecycle. The application, named **LabCheck — CCIT Lab Readiness**, records lifecycle transitions and displays them on the screen.

The application implements the following lifecycle callbacks:

- `onCreate()`
- `onStart()`
- `onResume()`
- `onPause()`
- `onStop()`
- `onRestart()`
- `onDestroy()`
- `onSaveInstanceState()`

Each lifecycle event is recorded with a timestamp and displayed in the application interface. The events are also logged through Android Logcat using the tag `LabCheckLifecycle`.

## Enhancements Implemented

**Enhancement 1: Application ID and Lab Room Display**

The application displays its current application ID, `com.example.aguirre_appdev`, and the active laboratory room label, `CompLab 1`, in the header section.

**Enhancement 2: Clear Log Button**

A Clear Log button was added to reset the lifecycle trace displayed on the screen. The application also preserves the lifecycle log during screen rotation using `onSaveInstanceState()`.

## Laboratory Discussion

**1. What happens to Activity lifecycle states during screen rotation versus pressing the Home button?**

When the device is rotated, Android recreates the Activity to accommodate the configuration change. The existing Activity goes through lifecycle callbacks such as `onPause()`, `onStop()`, and `onDestroy()`, followed by the creation of a new Activity through `onCreate()`, `onStart()`, and `onResume()`. The application uses `onSaveInstanceState()` to preserve the lifecycle log so that the previous trace can be restored after recreation.

When the Home button is pressed, the application moves to the background. The Activity goes through `onPause()` and `onStop()`, but it is not necessarily destroyed. When the user returns to the application, `onRestart()`, `onStart()`, and `onResume()` are called.

**2. How did Logcat help verify the state order?**

Android Logcat helped verify the sequence of Activity lifecycle callbacks by displaying timestamped messages under the `LabCheckLifecycle` tag. It allowed the lifecycle transitions to be monitored during application launch, backgrounding, returning to the application, and screen rotation. Comparing the Logcat output with the on-screen lifecycle trace helped confirm that the callbacks were being executed and recorded.

**3. What setup or Gradle sync issues were encountered?**

During implementation, an XML parsing error occurred in `activity_main.xml` because of an invalid or duplicated XML declaration. The issue was resolved by correcting the XML file and rebuilding the project. View Binding was also configured to allow the Java Activity to access the layout views through the generated `ActivityMainBinding` class. After the corrections, the project built and ran successfully.

## Testing and Results

The application was tested on a physical Android device. The following tests were completed successfully:

- Initial application launch and lifecycle logging.
- Manual check-in heartbeat button.
- Pressing the Home button and returning to the application.
- Activity recreation during screen rotation.
- Restoration of the lifecycle log after rotation.
- Clearing the on-screen lifecycle log.
- Screen rotation after clearing the log without application crashes.

**Result:** All seven functional tests passed. The application successfully demonstrated Activity lifecycle transitions, timestamped logging, application ID display, and rotation-safe log handling.