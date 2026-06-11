plugins {
    alias(libs.plugins.otpforwarder.android.feature)
}

android {
    namespace = "com.vijaykartik.otpforwarder.feature.email"
}

dependencies {
    implementation(project(":core:data"))
    implementation(project(":core:domain"))
    implementation(project(":core:network"))
    implementation(project(":core:security"))
}
