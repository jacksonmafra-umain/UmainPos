import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Enables Compose Multiplatform on a KMP library module.
 *
 * Only applies the two plugins — individual modules own their compose dependency set
 * via the `compose.xxx` DSL (e.g. `implementation(compose.ui)`), because that DSL is
 * registered by `org.jetbrains.compose` on the receiving module and is easier to use
 * from each module's own build.gradle.kts.
 *
 * Also wires the JetBrains navigation-compose dep into commonMain, since every feature
 * uses it.
 */
class AndroidComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply("org.jetbrains.kotlin.plugin.compose")
            apply("org.jetbrains.compose")
        }

        extensions.configure<KotlinMultiplatformExtension> {
            sourceSets.getByName("commonMain").dependencies {
                implementation(libs.findLibrary("jb-navigation-compose").get())
            }
        }
    }
}
