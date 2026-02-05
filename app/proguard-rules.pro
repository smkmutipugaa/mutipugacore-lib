# 1. CORE PROJECT RULES
# Mencegah GSON menghapus model data saat proses minify
-keep class com.mutipuga.core.model.** { *; }

# Mencegah obfuscation pada class-class di package core agar tetap bisa dipanggil
-keep class com.mutipuga.core.** { *; }

# 2. RETROFIT & OKHTTP
-keepattributes Signature, RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-keep class retrofit2.** { *; }
-keep interface retrofit2.** { *; }
-keep class okhttp3.** { *; }
-dontwarn retrofit2.**
-dontwarn okhttp3.**

# 3. GSON
-keep class com.google.gson.** { *; }
-keepattributes *Annotation*
-dontwarn com.google.gson.**

# 4. GLIDE
-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public class * extends com.bumptech.glide.module.LibraryGlideModule
-keep class com.bumptech.glide.** { *; }
-dontwarn com.bumptech.glide.**

# 5. ANDROID LIFECYCLE (ViewModel & LiveData)
-keep class androidx.lifecycle.** { *; }

# 6. DEBUGGING & STACKTRACES
# Simpan informasi baris untuk mempermudah pembacaan error di logcat (Crashlytics)
-keepattributes SourceFile,LineNumberTable