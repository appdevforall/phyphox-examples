plugins {
    id("com.android.application")
}

android {
    namespace = "org.example.watchhr"
    compileSdk = 36

    defaultConfig {
        applicationId = "org.example.watchhr"
        // Wear OS 3, the first Galaxy Watch release on Wear OS (Watch4).
        minSdk = 30
        // 35, not 36: apps targeting 36 must use the Health permissions instead of BODY_SENSORS.
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
