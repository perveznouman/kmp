# HelloKMP: a minimal Kotlin Multiplatform sample

One Kotlin module (`shared`) holds the logic. A Compose Android app and a SwiftUI iOS app both use it.

```
HelloKMP/
├── shared/                      ← Kotlin, shared by both apps
│   └── src/
│       ├── commonMain/          Greeting, Counter, `expect fun platformName()`
│       ├── androidMain/         `actual` using android.os.Build
│       ├── iosMain/             `actual` using UIKit's UIDevice
│       └── commonTest/          tests that run on every target
├── androidApp/                  Jetpack Compose UI → depends on :shared
└── iosApp/iosApp/               SwiftUI UI → `import Shared`
```

## Prerequisites
- JDK 17+ (`brew install --cask temurin@17`)
- Android Studio (includes the Android SDK and the Kotlin Multiplatform plugin)
- Xcode

## 1. Generate the Gradle wrapper (once)
```
brew install gradle
cd HelloKMP && gradle wrapper
```
(Opening the folder in Android Studio also works.)

## 2. Run the shared tests
```
./gradlew :shared:allTests
```

## 3. Android
Open `HelloKMP` in Android Studio and run the `androidApp` configuration.

## 4. iOS
1. In Xcode: File → New → Project → iOS App, name it `iosApp`, interface SwiftUI, and save it in `HelloKMP/iosApp/`.
   Replace the generated Swift files with the two files in `iosApp/iosApp/`.
2. Target → Build Phases → **+ New Run Script Phase**. Drag it above "Compile Sources" and paste:
   ```
   cd "$SRCROOT/.."
   ./gradlew :shared:embedAndSignAppleFrameworkForXcode
   ```
3. Target → Build Settings:
   - **Framework Search Paths**: `$(SRCROOT)/../shared/build/xcode-frameworks/$(CONFIGURATION)/$(SDK_NAME)`
   - **Other Linker Flags**: `-framework Shared`
   - **User Script Sandboxing**: `No`
4. Run on a simulator.

## Things to try
- Change `Greeting.greet()` in `commonMain`, then rebuild both apps. Both pick up the change.
- Add a new `expect`/`actual` pair, such as `currentTimeMillis()`.
- Add Ktor to `commonMain` to fetch JSON from a single shared API client.
