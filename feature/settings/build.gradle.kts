plugins {
    alias(libs.plugins.otpforwarder.android.feature)
}

android {
    namespace = "com.vijaykartik.otpforwarder.feature.settings"
}

dependencies {
    implementation(project(":core:data"))
    implementation(project(":core:model"))
    implementation(project(":core:security"))
}
