plugins {
    id("sentry.android.library")
    id("sentry.android.compose")
    id("sentry.koin")
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.umain.pos.compose"
        compileSdk = 36
        minSdk = 30
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:model"))
            implementation(project(":core:domain"))
            implementation(project(":core:designsystem"))
            implementation(project(":core:ui"))
            implementation(project(":feature:order"))
            implementation(project(":feature:payment"))
            implementation(project(":feature:card"))
            implementation(project(":feature:signature"))
            implementation(project(":feature:receipt"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)

            implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")
            implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.6.1")
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
        }
    }
}
