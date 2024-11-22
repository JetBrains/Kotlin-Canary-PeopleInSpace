pluginManagement {
    listOf(repositories, dependencyResolutionManagement.repositories).forEach {
        it.apply {
            google()
            mavenCentral()
            gradlePluginPortal()

            val kotlin_repo_url: String? by settings
            kotlin_repo_url?.let { maven(it) }
        }
    }

    resolutionStrategy {
        eachPlugin {
            if (requested.id.id.startsWith("com.google.cloud.tools.appengine")) {
                useModule("com.google.cloud.tools:appengine-gradle-plugin:${requested.version}")
            }
        }
    }
}

rootProject.name = "PeopleInSpace"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":app")
include(":wearApp")
include(":compose-desktop")
include(":compose-web")
include(":common")
include(":backend")
include(":graphql-server")
include(":mcp-server")

dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            val kotlin_version: String? by settings
            if (kotlin_version != null) {
                version("kotlin", kotlin_version)
            }

            val ksp_version: String? by settings
            if (ksp_version != null) {
                version("ksp", ksp_version)
            }
        }
    }
}