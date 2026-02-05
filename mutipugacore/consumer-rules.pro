# --- 1. CORE LIBRARY RULES ---
# Mencegah GSON menghapus model data saat proses minify di aplikasi konsumen
-keep class com.mutipuga.core.model.** { *; }

# Menjaga class core agar tetap bisa diakses oleh modul :app
-keep class com.mutipuga.core.** { *; }

# --- 2. RETROFIT & OKHTTP ---
# Menjaga anotasi dan tipe data agar networking tidak error setelah dipublish
-keepattributes Signature, RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-keep class retrofit2.** { *; }
-keep interface retrofit2.** { *; }
-keep class okhttp3.** { *; }
-dontwarn retrofit2.**
-dontwarn okhttp3.**

# --- 3. GSON ---
-keep class com.google.gson.** { *; }
-keepattributes *Annotation*
-dontwarn com.google.gson.**

# --- 4. GLIDE ---
# Menjaga komponen Glide agar loading gambar tetap jalan di aplikasi final
-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public class * extends com.bumptech.glide.module.LibraryGlideModule
-keep class com.bumptech.glide.** { *; }
-dontwarn com.bumptech.glide.**

# --- 5. VIEWMODEL & LIFECYCLE ---
# Memastikan ViewModel Helper yang kita buat di AppHelper tetap berfungsi
-keep class androidx.lifecycle.** { *; }

# --- 6. DEBUGGING ---
# Membantu tracing error jika terjadi crash di aplikasi konsumen
-keepattributes SourceFile,LineNumberTable