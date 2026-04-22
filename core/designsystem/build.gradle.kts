plugins {
    id("sentry.android.library")
    id("sentry.android.compose")
}

kotlin {
    android {
        namespace = "com.umain.pos.designsystem"
        compileSdk = 36
        minSdk = 30
    }
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.animation)
            implementation(compose.ui)
        }
    }
}
