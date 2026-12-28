# Keep JNI bridge entry points
-keepclasseswithmembernames class dev.elden.launcher.engine.NativeBridge {
    native <methods>;
}
-keep class dev.elden.launcher.runtime.** { *; }
