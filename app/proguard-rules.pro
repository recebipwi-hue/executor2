-keep class com.roblox.executor.** { *; }
-keepattributes *Annotation*
-keepattributes JavascriptInterface
-keepattributes Signature
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
