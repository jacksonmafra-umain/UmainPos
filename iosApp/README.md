# iosApp

The Swift sources here (`iOSApp.swift`, `ContentView.swift`) are ready, but an **Xcode project**
(`iosApp.xcodeproj`) is not generated automatically — create it once:

1. In Xcode: *File → New → Project → iOS App*, product name **iosApp**, interface **SwiftUI**,
   language **Swift**. Point it at this `iosApp/` directory and replace the generated
   `iOSApp.swift` + `ContentView.swift` with the files already here.
2. Add a *Run Script Phase* before *Compile Sources*:
   ```sh
   cd "$SRCROOT/.."
   ./gradlew :composeApp:embedAndSignAppleFrameworkForXcode
   ```
3. In *Build Settings → Framework Search Paths*, add:
   `$(SRCROOT)/../composeApp/build/xcode-frameworks/$(CONFIGURATION)/$(SDK_NAME)`.
4. *Link Binary With Libraries* → add `ComposeApp.framework`.
5. Build & Run on an iOS Simulator.

The shared Compose UI is invoked through `IosEntryKt.MainViewController()` — defined in
`composeApp/src/iosMain/kotlin/com/umain/pos/IosEntry.kt`.
