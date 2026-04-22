import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "com.umain.pos.buildlogic"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(libs.versions.java.get().toInt())
    }
}

dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.kotlin.gradle.plugin)
    // Note: kotlin-compose-compiler-plugin and koin-compiler-gradle-plugin are applied by id
    // in the convention plugins (pluginManager.apply(...)), so we don't need them on the
    // build-logic compile classpath. Leaving them out avoids pulling Kotlin-2.3-compiled
    // metadata into Gradle's embedded Kotlin 2.0 compiler.
}

// Gradle 8.14 embeds Kotlin 2.0 to compile build-logic. The Kotlin 2.3 plugin deps we
// reference on compileOnly were compiled with metadata version 2.3.0, which the 2.0 compiler
// rejects by default. This flag relaxes that check — safe because we only use stable API
// surface (KotlinMultiplatformExtension, ApplicationExtension, etc.).
tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        freeCompilerArgs.add("-Xskip-metadata-version-check")
    }
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "sentry.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "sentry.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidFeature") {
            id = "sentry.android.feature"
            implementationClass = "AndroidFeatureConventionPlugin"
        }
        register("androidCompose") {
            id = "sentry.android.compose"
            implementationClass = "AndroidComposeConventionPlugin"
        }
        register("koin") {
            id = "sentry.koin"
            implementationClass = "KoinConventionPlugin"
        }
    }
}
