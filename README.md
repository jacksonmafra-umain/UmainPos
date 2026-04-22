# UmainPos demo


Hey, if you're reading this, you're probably the next pair of eyes on the UmainPos demo. A few things you should know up front, in the spirit of saving you an hour of head-scratching.

This is a tiny Compose Multiplatform POS app, Android + iOS, one shared `composeApp` that drives both. The flow is sit at Table 19, build an order, charge the customer, watch the card-reader animation run through waiting → reading → approved → finalizing, capture a signature, print the receipt. The design lives in `UmainPos.pen`, open it in Pencil before diving into the Kotlin, it's the source of truth for every color, radius, and motion spec.

The stack is aggressively bleeding-edge on purpose: Kotlin 2.3.20 K2, Gradle 9.3.1, AGP 9.1.0-alpha08, Compose Multiplatform 1.7+, Koin 4.2 with the brand-new kotlinc compiler plugin. That combination is a bit of a minefield right now and you'll see the scars in the commit history. A few specific things I want you to know so you don't re-litigate them:

The android app module uses direct maven coordinates in its `dependencies {}` block instead of the version catalog. The `libs.xxx` accessors were failing to resolve specifically in that module under this AGP/Gradle combo, something to do with type-safe accessor generation and AGP 9's built-in Kotlin stepping on it. Versions are still pinned in the toml; I just didn't want to spend another hour fighting it when literal strings worked. Feel free to migrate back once the tooling settles.

Koin is wired up with the plain `module { single<T> { ... } }` DSL, not annotations + compiler plugin. I originally had `@Module @ComponentScan class DomainModule` and `DomainModule().module`, but the 1.0.0-RC2 compiler plugin's generated-source package isn't where the `org.koin.ksp.generated` import expects it, and on an alpha AGP with a K2 compiler it's too fragile for a demo. We only register one thing (the mock payment processor), so the hand-written module is cleaner anyway. When the plugin stabilizes, swap it back, the annotations are already imported.

Payment is completely scripted. `MockPaymentProcessor` emits a fixed sequence of `CardReaderState`s with `delay()`s between them, 5 seconds waiting, 800ms reading, 600ms approved, 500ms finalizing. There's a `PaymentProcessor` interface in front of it so dropping in a real terminal SDK is a one-file swap. I didn't wire one up because none of this hardware is on my desk.

The iOS side ships as Swift sources (`iosApp/iosApp/*.swift`) and a README on how to create the Xcode project around them, no `.xcodeproj` in the repo because generating one by hand is painful and Xcode will do it in two minutes anyway. The `MainViewController()` export from `composeApp/iosMain` is what you wire up.

The `android.builtInKotlin=false` + `android.newDsl=false` bypass flags I was using earlier are gone, we're on the proper `com.android.kotlin.multiplatform.library` plugin now. Each KMP module configures its Android target inside `kotlin { android { namespace = …; compileSdk; minSdk } }` rather than a top-level `android { }` block. That's the AGP 9+ way.

Edge-to-edge is on. `App.kt` wraps `AppNav()` in a `safeDrawingPadding()` box so content stays above the status bar and gesture pill, and the theme paints both system bars transparent so the app background bleeds to the hardware edges. Every screen still has a painted-in status bar row from the design (the "9:41 · signal · wifi · battery" mock), because that's what the mockups asked for. If you don't want that double-bar look on a real device, strip the `PosStatusBar` refs from each feature module, or I can, just say the word.

Motion was a first-class ask. Screen transitions are shared-axis X (slide + fade), the amount display uses `AnimatedContent` to re-roll digits on keypad taps, keypad keys do a subtle scale-down on press, the countdown ring sweeps 360° over the 5s wait, the contactless glyph pulses infinitely while idle, the card art springs in from the bottom and cross-fades its fill between states, the approved amount turns green and pulses once, the receipt check scales in with a spring and the meta rows fade up staggered by 40ms each. All the timings are written down in `core:designsystem/Motion.kt` and annotated as notes next to each frame in `UmainPos.pen`, keep them in sync if you change either.

To actually run it: `./gradlew :androidApp:installDebug` once you have a device or emulator. First build takes a while because CMP pulls a lot of artifacts; subsequent runs are cached. If the build ever goes sideways, nine times out of ten it's one of the alpha dependencies updating and breaking something, scroll the git log for similar errors.

That's it. Holler if anything looks weird.
