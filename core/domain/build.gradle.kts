plugins {
    id("sentry.android.library")
    id("sentry.koin")
}

kotlin {
    android {
        namespace = "com.umain.pos.domain"
        compileSdk = 36
        minSdk = 30
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:model"))
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
            implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.6.1")
        }
    }
}
