plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.mutipuga.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.mutipuga.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        // Harus TRUE karena AppHelper menggunakan ViewBinding helpers
        viewBinding = true
    }

    compileOptions {
        // Disarankan menggunakan Java 21 agar sinkron dengan jvmToolchain
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

// PERBAIKAN: Blok Kotlin dipindahkan ke luar blok android agar tidak error
kotlin {
    jvmToolchain(21)
}

dependencies {
    // Menghubungkan ke library lokal kamu
    implementation(project(":mutipugacore"))

    // Library UI standar
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
}