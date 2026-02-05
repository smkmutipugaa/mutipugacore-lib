plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android) // Pastikan plugin Kotlin tetap ada
    id("maven-publish")
}

android {
    namespace = "com.mutipuga.core"
    compileSdk = 35

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildFeatures {
        viewBinding = true
    }

    // Konfigurasi agar JitPack bisa membungkus library dengan benar
    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    api(libs.glide)
    api(libs.retrofit)
    api(libs.convertergson)
    api(libs.androidx.lifecycle.viewmodel.ktx)
    api(libs.androidx.lifecycle.livedata.ktx)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
}

// Perbaikan pada bagian publishing
afterEvaluate {
    publishing {
        publications {
            register<MavenPublication>("release") {
                // Menghubungkan output build release ke publikasi maven
                from(components["release"])

                // Catatan: GroupId dan Version biasanya otomatis diatur oleh JitPack,
                // tapi mendefinisikannya di sini sebagai fallback tetap aman.
                groupId = "com.github.smkmutipugaa"
                artifactId = "mutipugacore"
                version = "1.0.1" // Naikkan versi karena v1.0.0 tadi gagal build
            }
        }
    }
}