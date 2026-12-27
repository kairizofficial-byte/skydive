pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            when (requested.id.id) {
                "com.android.application" -> useVersion("8.4.0")
                "com.android.library" -> useVersion("8.4.0")
                "org.jetbrains.kotlin.android" -> useVersion("2.0.0")
                "org.jetbrains.kotlin.plugin.compose" -> useVersion("2.0.0")
            }
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "SkyDive"
include(":app")