# Lab Activity 0: Android First Build

## Laboratory Discussion

Setting up the native Android Java development environment provided an opportunity to understand the requirements of Android application development. One of the challenges encountered was configuring the Android emulator on my personal computer. The emulator initially failed to launch because of a WHPX (Windows Hypervisor Platform) error. Although hardware virtualization was enabled through SVM Mode in the BIOS and the processor met the Hyper-V requirements, Windows did not recognize the required virtualization features.

To work around this issue, I decided to use my Infinix HOT 60 Pro as a physical testing device. I enabled Developer Options and USB Debugging, connected the phone to my computer through USB, and configured Android Studio Device Mirroring. This allowed me to run and preview the application directly on my phone instead of relying on the Android emulator.

Another important part of the setup was allowing Android Studio to configure the Gradle build system and download the necessary project dependencies. The initial project synchronization completed successfully, allowing me to build and run the Java application.

Through this activity, I gained a better understanding of the Android development environment, project structure, Gradle build system, and the role of the Android SDK. I also learned that Android applications can be tested using physical Android devices through USB Debugging when emulator virtualization is unavailable.

Overall, this activity helped me become familiar with Android Studio, Java-based Android development, application deployment, and the initial build process.