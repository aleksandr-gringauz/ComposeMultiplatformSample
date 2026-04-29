rootProject.name = "ComposeMultiplatformSample"

pluginManagement {
    includeBuild("../dd-sdk-android-gradle-plugin")
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

includeBuild("../dd-sdk-android-gradle-plugin") {
    dependencySubstitution {
        substitute(module("com.datadoghq:dd-sdk-android-gradle-plugin-kcp-common"))
            .using(project(":dd-sdk-android-gradle-plugin-kcp-common"))
        substitute(module("com.datadoghq:dd-sdk-android-gradle-plugin-kcp-kotlin20"))
            .using(project(":dd-sdk-android-gradle-plugin-kcp-kotlin20"))
        substitute(module("com.datadoghq:dd-sdk-android-gradle-plugin-kcp-kotlin21"))
            .using(project(":dd-sdk-android-gradle-plugin-kcp-kotlin21"))
        substitute(module("com.datadoghq:dd-sdk-android-gradle-plugin-kcp-kotlin22"))
            .using(project(":dd-sdk-android-gradle-plugin-kcp-kotlin22"))
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":composeApp")