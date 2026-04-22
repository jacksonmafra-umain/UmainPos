import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Applied to every KMP library module. Uses AGP 9's new `com.android.kotlin.multiplatform.library`
 * plugin, which replaces `com.android.library` for KMP modules. The Android target is configured
 * via `kotlin { android { … } }` in each module's own build file — this convention plugin only
 * sets up iOS targets, toolchain, and hierarchy template.
 *
 * See: https://developer.android.com/kotlin/multiplatform/plugin
 */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply("org.jetbrains.kotlin.multiplatform")
            apply("com.android.kotlin.multiplatform.library")
        }

        extensions.configure<KotlinMultiplatformExtension> {
            jvmToolchain(libs.findVersion("java").get().requiredVersion.toInt())
            iosX64()
            iosArm64()
            iosSimulatorArm64()
            applyDefaultHierarchyTemplate()
        }
    }
}
