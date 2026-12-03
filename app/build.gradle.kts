plugins {
    id("com.android.application") version "8.6.1"
    id("org.jetbrains.kotlin.android") version "2.0.20"
}

android {
    namespace = "ru.schoolbellwidget"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.schoolbellwidget"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
