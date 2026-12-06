plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.green.virtualspace"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.green.virtualspace"
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
