plugins {
    alias(libs.plugins.android.library)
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

    publishing {
        singleVariant("release") { withSourcesJar() }
    }

    // Gunakan Java 21 di sini agar sinkron
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

// PERBAIKAN: Taruh di luar blok android dan gunakan versi 21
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

afterEvaluate {
    publishing {
        publications {
            register<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.smkmutipuga"
                artifactId = "mutipugacore"
                version = "1.0.0"
            }
        }
    }
}