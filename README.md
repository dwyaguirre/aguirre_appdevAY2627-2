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

# Lab Activity 2: Layout Hierarchy & Explicit/Implicit Intents

## Implementation

Lab Activity 2 focused on designing responsive Android user interfaces using different layout containers and implementing communication between Activities through explicit and implicit Intents.

The application was expanded to include a workstation inspection interface. The main screen allows the user to select a workstation and open its corresponding inspection form through `StationDetailActivity`. The application passes workstation information between Activities using Intent extras.

The implementation used the following layouts:

- `ConstraintLayout`
- `LinearLayout`
- `RelativeLayout`

It also introduced explicit Intents for navigating between Activities and implicit Intents for accessing external Android functionality.

## Enhancements Implemented

**Enhancement 1: Multiple Workstation Selection**

A workstation selection feature was added to allow users to switch between at least three sample workstations: PC-07, PC-08, and PC-09, before opening `StationDetailActivity`.

This allows the user to inspect different workstations without needing separate Activities for each workstation.

**Enhancement 2: Implicit Intent for Maintenance Support**

An implicit Intent using `Intent.ACTION_DIAL` was implemented as a quick-support action for contacting laboratory maintenance. This allows Android to open an available dialer application with the specified contact number.

## Laboratory Discussion

**1. Compare when to use ConstraintLayout, LinearLayout, and RelativeLayout.**

`ConstraintLayout` is useful for creating complex and responsive interfaces by positioning views relative to other views or the parent layout. It helps reduce deeply nested layouts.

`LinearLayout` is appropriate when arranging views in a single horizontal or vertical direction. It is useful for organizing buttons, text fields, and other interface components in a straightforward sequence.

`RelativeLayout` positions views relative to the parent or other views. It can be used when certain elements need to be positioned in relation to one another, although ConstraintLayout provides more flexibility for complex layouts.

**2. Explain the difference between explicit and implicit Intents in LabCheck.**

An explicit Intent identifies a specific component or Activity that Android should open. In this activity, it is used to launch `StationDetailActivity` from the main workstation interface while passing workstation information through Intent extras.

An implicit Intent specifies an action rather than a particular application component. The maintenance support feature uses `Intent.ACTION_DIAL` to request that Android open an appropriate dialer application.

## Testing and Results

The application was tested to verify the workstation selection interface, Activity navigation, data passing, and maintenance support functionality.

The following features were verified:

- Switching between PC-07, PC-08, and PC-09.
- Opening `StationDetailActivity` using an explicit Intent.
- Passing workstation information between Activities.
- Displaying the selected workstation's information in the inspection screen.
- Launching the device dialer using an implicit Intent.

**Result:** The implemented features and functional tests passed. The application successfully demonstrated different layout structures, explicit Activity navigation, Intent data passing, and implicit Intent integration.

# Lab Activity 3: Fragments, RecyclerView & CardView

## Implementation

Lab Activity 3 focused on implementing modular user interfaces using Fragments and displaying workstation information through RecyclerView and CardView.

The application was modified to use `StationListFragment` as the main workstation interface hosted inside `MainActivity` through a `FragmentContainerView`.

A `Workstation` model class was introduced to represent individual workstations, including their ID, station code, laboratory room, status, and issue note. The `StationAdapter` class handles the presentation of workstation data inside RecyclerView cards.

The implementation includes the following components:

- `Workstation.java` — represents workstation information.
- `StationAdapter.java` — manages workstation items and their presentation.
- `StationListFragment.java` — displays and filters the workstation list.
- `fragment_station_list.xml` — defines the Fragment interface.
- `item_station_card.xml` — defines the appearance of each workstation card.
- `MainActivity.java` — hosts the workstation Fragment.
- `StationDetailActivity.java` — provides the workstation inspection form.

An `ActivityResultLauncher` was also implemented to receive updated workstation information from `StationDetailActivity` and refresh the list when the user returns.

## Enhancements Implemented

**Enhancement 1: Needs Check Filter**

A third filter button labeled **Needs Check** was added alongside the existing All and Issues buttons.

This allows users to isolate workstations with the Needs Check status separately from workstations with an Issue Logged status.

The application now supports three filtering options:

- **All** — displays every workstation.
- **Issues** — displays workstations with the Issue Logged status.
- **Needs Check** — displays only workstations with the Needs Check status.

**Enhancement 2: Color-Coded Workstation Status**

Status text inside the workstation cards was color-coded to make workstation conditions easier to identify.

The following colors were implemented:

- **Ready** — Green (`#4CAF50`)
- **Needs Check** — Amber (`#FFC107`)
- **Issue Logged** — Red (`#F44336`)

This provides a clearer visual distinction between normal workstations and those requiring attention.

## Laboratory Discussion

**1. What are the responsibilities of a Fragment compared to an Activity?**

An Activity represents a complete application screen and manages its lifecycle and overall interaction with the Android system. In this application, `MainActivity` serves as the host for the workstation interface.

A Fragment represents a reusable and modular portion of an Activity's user interface. `StationListFragment` manages the workstation list, filter buttons, RecyclerView, and interactions with individual workstation cards.

Using a Fragment separates the workstation interface from the Activity that hosts it, making the application easier to organize and maintain.

**2. Why does declaring a Fragment in both XML using android:name and adding it through FragmentTransaction cause click interception issues?**

Declaring a Fragment through the `android:name` attribute in XML automatically creates an instance when the Activity loads its layout. If the application also adds another instance through a `FragmentTransaction`, it can result in duplicate or overlapping Fragment instances.

These overlapping interfaces may cause unexpected behavior, including touch events being intercepted by the wrong Fragment.

To avoid this problem, the application's `FragmentContainerView` does not declare an `android:name` attribute. Instead, `MainActivity` creates and manages the Fragment through a `FragmentTransaction`, adding it only when `savedInstanceState` is null.

**3. How does applyCurrentFilter() keep the UI consistent after returning from StationDetailActivity?**

The `applyCurrentFilter()` method updates the RecyclerView based on the currently selected filter.

When a workstation is opened, `StationDetailActivity` receives its existing information. After the user changes the status or issue note and saves the inspection, the `ActivityResultLauncher` receives the updated information.

The Fragment then updates the corresponding workstation in its master list and calls `applyCurrentFilter()` again. This ensures that the displayed workstation cards reflect the latest information while preserving the currently selected filter.

## Testing and Results

The application was tested on a physical Android device to verify Fragment hosting, workstation card display, filtering, Activity navigation, and data updates.

The following tests were completed:

- Launching the application and displaying `StationListFragment` inside `MainActivity`.
- Displaying all three sample workstations using RecyclerView and CardView.
- Filtering the workstation list using the All button.
- Filtering the list using the Issues button.
- Filtering the list using the Needs Check button.
- Verifying the color-coded status text for Ready, Needs Check, and Issue Logged.
- Opening `StationDetailActivity` by selecting a workstation card.
- Updating a workstation's status and issue note.
- Returning to the workstation list and verifying that the updated information is displayed.

**Result:** All five screenshot evidence outputs and the corresponding functional checks were completed successfully. The application demonstrated Fragment-based UI management, RecyclerView and CardView integration, workstation filtering, color-coded status indicators, and returning updated inspection data through `ActivityResultLauncher`.