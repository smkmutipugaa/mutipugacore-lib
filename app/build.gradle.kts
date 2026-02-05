plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android) // Tambahkan ini agar mendukung Kotlin di modul app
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
        // Tetap true agar bisa menggunakan viewBinding helper dari core
        viewBinding = true
    }

    compileOptions {
        // Menggunakan Java 21 agar sinkron dengan JitPack dan modul core
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

kotlin {
    // Memastikan modul app juga menggunakan Java 21
    jvmToolchain(21)
}

dependencies {
    // Saat pengembangan lokal, gunakan ini:
    implementation(project(":mutipugacore"))

    // NANTI: Jika ingin ngetes hasil JitPack, ganti baris di atas dengan:
    // implementation("com.github.smkmutipugaa:mutipugacore:v1.0.2")

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
}