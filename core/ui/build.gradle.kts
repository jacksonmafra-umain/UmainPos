plugins {
    id("sentry.android.library")
    id("sentry.android.compose")
}

kotlin {
    android {
        namespace = "com.umain.pos.ui"
        compileSdk = 36
        minSdk = 30
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:model"))
            implementation(project(":core:domain"))
            implementation(project(":core:designsystem"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.materialIconsExtended)
            implementation(compose.animation)
            implementation(compose.ui)
        }
    }
}
