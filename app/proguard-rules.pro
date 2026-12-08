-keep class * extends androidx.room.RoomDatabase { *; }
-keep @androidx.room.Entity class * { *; }
-keepclassmembers class * {
    @androidx.room.TypeConverter <methods>;
}
-keepclassmembers enum com.proximity.app.data.** {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
-dontwarn androidx.room.paging.**

-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
}

-keep class net.zetetic.database.** { *; }
-keep class net.zetetic.database.sqlcipher.** { *; }
-keepclasseswithmembernames class * {
    native <methods>;
}

-keep class androidx.camera.core.** { *; }
-keep class androidx.camera.lifecycle.** { *; }
-keep class androidx.camera.view.** { *; }
-dontwarn androidx.camera.**
-dontwarn com.google.zxing.**

-keep class com.airbnb.lottie.** { *; }
-dontwarn javax.annotation.**

-keep class com.proximity.app.accessibility.UssdDialogReaderService { *; }
-keep class com.proximity.app.receivers.SmsMonitorReceiver { *; }

-keepclassmembers class * implements android.os.Parcelable {
    public static final ** CREATOR;
}

-keep class androidx.compose.runtime.snapshots.SnapshotStateList { *; }
-keepclassmembers class androidx.compose.runtime.snapshots.SnapshotStateList { *; }
-keep class androidx.compose.runtime.snapshots.SnapshotStateMap { *; }
-keepclassmembers class androidx.compose.runtime.snapshots.SnapshotStateMap { *; }

-keep class androidx.compose.runtime.CompositionLocal { *; }
-keepclassmembers class androidx.compose.runtime.CompositionLocal { *; }
-keep class androidx.compose.runtime.MutableState { *; }
-keepclassmembers class androidx.compose.runtime.MutableState { *; }
-keep class androidx.compose.runtime.SnapshotStateKt { *; }
