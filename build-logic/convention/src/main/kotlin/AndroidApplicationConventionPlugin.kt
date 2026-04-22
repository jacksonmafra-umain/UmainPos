import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/**
 * Applied to `:androidApp`. This is a plain Android application that consumes the KMP
 * `:composeApp` library.
 *
 * AGP 9 ships built-in Kotlin for Android apps — no need to apply `kotlin.android` ourselves.
 * We still apply `kotlin.plugin.compose` because the Compose compiler plugin is separate.
 */
class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply("com.android.application")
            apply("org.jetbrains.kotlin.plugin.compose")
        }

        extensions.configure<ApplicationExtension> {
            compileSdk = libs.findVersion("compileSdk").get().requiredVersion.toInt()
            defaultConfig {
                minSdk = libs.findVersion("minSdk").get().requiredVersion.toInt()
                targetSdk = libs.findVersion("targetSdk").get().requiredVersion.toInt()
            }
            compileOptions {
                val jv = JavaVersion.toVersion(libs.findVersion("java").get().requiredVersion)
                sourceCompatibility = jv
                targetCompatibility = jv
            }
            buildFeatures {
                compose = true
            }
        }
    }
}
