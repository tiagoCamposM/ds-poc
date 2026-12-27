pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ds-poc"
include(":app", ":core", ":designsystem:core", ":designsystem:components", ":feature-upload", ":feature-address", ":feature-bottomsheet", ":feature-error", ":feature-chart", ":feature-calendar", ":feature-creditcard")
