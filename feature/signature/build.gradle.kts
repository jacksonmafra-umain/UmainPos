plugins {
    id("sentry.android.feature")
}

kotlin {
    android {
        namespace = "com.umain.pos.feature.signature"
        compileSdk = 36
        minSdk = 30
    }
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.materialIconsExtended)
            implementation(compose.animation)
            implementation(compose.ui)
        }
    }
}
