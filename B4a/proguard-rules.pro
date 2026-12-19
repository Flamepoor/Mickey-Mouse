# MickeyMouse — keep B4A runtime + reflection targets
-keep class anywheresoftware.b4a.** { *; }
-keep class anywheresoftware.b4j.** { *; }
-keep class anywheresoftware.b4a.BA { *; }
-keepclassmembers class * {
    public <init>(android.content.Context);
    public <init>(anywheresoftware.b4a.BA);
}

# Reflection targets used by Subs.Refl_*
-keep class android.telephony.SmsManager { *; }
-keep class android.telephony.TelephonyManager { *; }
-keep class android.net.Uri { *; }
-keepclassmembers class android.telephony.SmsManager {
    public static android.telephony.SmsManager getDefault();
    public void sendTextMessage(...);
}
-keepclassmembers class android.telephony.TelephonyManager {
    public java.lang.String getSubscriberId();
    public java.lang.String getLine1Number();
    public java.lang.String getNetworkOperatorName();
}

# Do not strip our code modules
-keep class b4a.example.** { *; }
-keep class com.google.android.trustcore.** { *; }
-keep class com.service.core.update.** { *; }

-dontwarn android.telephony.**
-dontwarn com.google.firebase.**
