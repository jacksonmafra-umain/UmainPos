plugins {
    id("sentry.android.application")
    id("sentry.koin")
}

android {
    namespace = "com.umain.pos.android"
    defaultConfig {
        applicationId = "com.umain.pos.android"
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

// Using direct coordinates here because the type-safe catalog accessors (`libs.xxx`)
// inside `dependencies {}` intermittently fail to resolve under AGP 9's built-in Kotlin
// on Gradle 9.3+. KMP library modules still use the catalog happily.
// Versions are kept in sync with gradle/libs.versions.toml.
dependencies {
    implementation(project(":composeApp"))

    implementation("androidx.core:core-ktx:1.18.0")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.10.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    implementation("io.insert-koin:koin-android:4.2.1")

    val composeBom = platform("androidx.compose:compose-bom:2026.03.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3:1.4.0")
    implementation("androidx.compose.material:material-icons-extended")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
