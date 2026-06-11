plugins {
    alias(libs.plugins.otpforwarder.android.feature)
}

android {
    namespace = "com.vijaykartik.otpforwarder.feature.onboarding"
}

dependencies {
    implementation(project(":core:model"))
}
