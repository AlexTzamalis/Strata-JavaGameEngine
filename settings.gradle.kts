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

// Gives every module a unique project name (for example "engine-core"
// and "game-core") while keeping a nested folder layout.
// it helps a lot with the structure of the engine and the game separation
fun module(name: String, dir: String) {
  include(":$name")
  project(":$name").projectDir = file(dir)
}

module("engine-core", "engine/core")
module("engine-graphics", "engine/graphics")
module("engine-scene", "engine/scene")
module("engine-framework", "engine/framework")
module("engine-backend-desktop", "engine/backend-desktop")
module("engine-backend-headless", "engine/backend-headless")
module("engine-tools", "engine/tools")
module("engine-editor", "engine/editor")
module("game-core", "game/core")
module("game-desktop", "game/desktop")
module("game-editor-launcher", "game/editor-launcher")
module("engine-backend-android", "engine/backend-android")
module("game-android", "game/android")
