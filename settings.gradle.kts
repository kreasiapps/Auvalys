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

rootProject.name = "Auvalys"

include(":engine")
include(":desktop")

// The Android app needs an Android SDK. Keep it out of desktop-only builds so
// NadaKreasi can be compiled and packaged on Linux without resolving AGP.
val includeAndroid = providers.gradleProperty("nadakreasi.includeAndroid")
    .map(String::toBoolean)
    .orElse(
        providers.environmentVariable("ANDROID_HOME").isPresent ||
            providers.environmentVariable("ANDROID_SDK_ROOT").isPresent ||
            file("local.properties").isFile
    )
    .get()
if (includeAndroid) {
    include(":app")
}
