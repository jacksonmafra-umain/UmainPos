import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Applied to `:feature:*` modules. Adds Compose, Koin, and the shared core dependencies
 * that every feature needs. Feature modules do not need to declare these manually.
 */
class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply("sentry.android.library")
            apply("sentry.android.compose")
            apply("sentry.koin")
        }

        extensions.configure<KotlinMultiplatformExtension> {
            sourceSets.getByName("commonMain").dependencies {
                implementation(project(":core:model"))
                implementation(project(":core:domain"))
                implementation(project(":core:designsystem"))
                implementation(project(":core:ui"))
            }
            sourceSets.getByName("androidMain").dependencies {
                implementation(libs.findLibrary("androidx-lifecycle-viewmodel-compose").get())
            }
        }
    }
}
