// Tells Gradle (the build tool) where to find plugins and libraries,
// and which modules make up the project. OnePulse has one module: "app".
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "OnePulse"
include(":app")
