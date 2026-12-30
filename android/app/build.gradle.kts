plugins {
    id("com.android.application") version "8.1.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
}

dependencyManagement {
    dependencies {
        // Room (part of Android Jetpack)
        implementation(platform("androidx.room:room-bom:2.5.0"))
        implementation("androidx.room:room-ktx")
        implementation("androidx.room:room-runtime")
        kapt("androidx.room:room-compiler")

        // Lifecycle
        implementation(platform("androidx.lifecycle:lifecycle-bom:2.6.1"))
        implementation("androidx.lifecycle:lifecycle-viewmodel-ktx")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx")

        // Material Design
        implementation("androidx.material:material")
        implementation("androidx.material:material-icons")

        // Coroutines
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android")
    }
}