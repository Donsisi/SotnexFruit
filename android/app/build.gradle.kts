
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.sotnex.fruit"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.sotnex.fruit"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1.0.0"
    }

    sourceSets {
        getByName("main") {
            manifest.srcFile("src/quick/AndroidManifest.xml")
            java.setSrcDirs(listOf("src/quick/java"))
            res.setSrcDirs(listOf("src/quick/res"))
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
