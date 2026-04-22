pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

rootProject.name = "UmainPos"

include(
    ":androidApp",
    ":composeApp",
    ":core:model",
    ":core:domain",
    ":core:designsystem",
    ":core:ui",
    ":feature:order",
    ":feature:payment",
    ":feature:card",
    ":feature:signature",
    ":feature:receipt",
)
