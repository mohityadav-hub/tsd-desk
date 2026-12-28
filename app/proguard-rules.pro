# Keep Room entities, DAOs, and reflection-free helpers
-keep class com.mohit.officemsgsorter.storage.** { *; }
-keep class com.mohit.officemsgsorter.rules.** { *; }
-keep class com.mohit.officemsgsorter.helpers.** { *; }
-keep class * extends androidx.room.RoomDatabase

# Keep ML Kit Vision & Play Services OCR entrypoints
-keep class com.google.mlkit.** { *; }
-keep class com.google.android.gms.vision.** { *; }
-dontwarn com.google.errorprone.annotations.**
-dontwarn javax.annotation.**

