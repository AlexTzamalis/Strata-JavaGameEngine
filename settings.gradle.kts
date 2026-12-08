// Root settings: Plugin and dependenct sources, and the module list.

pluginManagement {
    // Convention plugins live in ...
    includeBuild("build-logic")
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    // All repositories are declared here, once, for the whole build.
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "strata"

