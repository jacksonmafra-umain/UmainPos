import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Enables Koin compile-time DI (Koin Compiler Plugin 1.0.0-RC1).
 * Works for KMP libraries (wires deps into commonMain) and for plain Android/JVM modules
 * (wires via the normal `dependencies { implementation(...) }` configuration).
 */
class KoinConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("io.insert-koin.compiler.plugin")

        val koinCore = libs.findLibrary("koin-core").get()
        val koinCompose = libs.findLibrary("koin-compose").get()
        val koinComposeVm = libs.findLibrary("koin-compose-viewmodel").get()
        val koinAnnotations = libs.findLibrary("koin-annotations").get()

        val kmp = extensions.findByType(KotlinMultiplatformExtension::class.java)
        if (kmp != null) {
            kmp.sourceSets.getByName("commonMain").dependencies {
                implementation(koinCore)
                implementation(koinCompose)
                implementation(koinComposeVm)
                implementation(koinAnnotations)
            }
        } else {
            dependencies {
                add("implementation", koinCore)
                add("implementation", koinCompose)
                add("implementation", koinComposeVm)
                add("implementation", koinAnnotations)
            }
        }
    }
}
