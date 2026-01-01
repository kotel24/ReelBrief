rootProject.name = "ReelBrief"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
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

// 1. Точки входа
include(":composeApp")

// 2. Common (Общие утилиты и архитектура)
include(":common:logger")
include(":common:utils")
include(":common:mvi:mvi-general")
include(":common:mvi:mvi-koin-voyager")

// 3. Core (Ядро)
include(":core:database")
include(":core:network")
include(":core:resources") // Исправлено с 'recources'

// 4. Components (Бизнес-логика и данные)
include(":components:movies")

// 5. Features (UI экраны)
include(":features:main-screen:main-screen-api")
include(":features:main-screen:main-screen-impl")
include(":features:movie-screens:movie-screens-api")
include(":features:movie-screens:movie-screens-impl")