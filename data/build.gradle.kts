plugins {
    alias(libs.plugins.codehong.android.library)
    alias(libs.plugins.codehong.android.hilt)
    alias(libs.plugins.codehong.android.network)
    alias(libs.plugins.kotlinx.serialization)
}

android {
    namespace = "com.codehong.app.cryptocurrency.data"
}

dependencies {
    implementation(project(":domain"))

    implementation(codehonglibs.network)
    implementation(codehonglibs.architecture)
    implementation(codehonglibs.util)
    implementation(libs.kotlinx.serialization)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}