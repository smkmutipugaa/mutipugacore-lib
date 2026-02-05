plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    // Gunakan versi stabil (2.0.0) agar tidak bentrok 'unknown version'
    id("org.jetbrains.kotlin.android") version "2.0.0" apply false
}