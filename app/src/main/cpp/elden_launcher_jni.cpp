#include <jni.h>
#include <android/log.h>

//
// JNI glue for Elden Launcher. The runtime-specific implementations live in the
// upstream runtime libraries; see RUNTIME_INTEGRATION.md for how they are linked.
// Stubs below log and return neutral values so the launcher compiles standalone.
//

#define LOG_TAG "EldenLauncherJNI"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

extern "C" {

JNIEXPORT void JNICALL
Java_dev_elden_launcher_engine_NativeBridge_setGraphicsProfile(JNIEnv*, jobject, jint profileId) {
    LOGI("setGraphicsProfile(%d)", profileId);
}

JNIEXPORT void JNICALL
Java_dev_elden_launcher_engine_NativeBridge_setResolutionScale(JNIEnv*, jobject, jfloat scale) {
    LOGI("setResolutionScale(%.2f)", scale);
}

JNIEXPORT void JNICALL
Java_dev_elden_launcher_engine_NativeBridge_setAnisotropy(JNIEnv*, jobject, jint level) {
    LOGI("setAnisotropy(%d)", level);
}

JNIEXPORT void JNICALL
Java_dev_elden_launcher_engine_NativeBridge_configureFrameGeneration(JNIEnv*, jobject, jboolean enabled, jint multiplier, jint quality) {
    LOGI("configureFrameGeneration(enabled=%d multiplier=%d quality=%d)", enabled, multiplier, quality);
}

JNIEXPORT void JNICALL
Java_dev_elden_launcher_engine_NativeBridge_applyCpuTuning(JNIEnv*, jobject, jlong affinityMask, jboolean sustained) {
    LOGI("applyCpuTuning(mask=%lld sustained=%d)", (long long)affinityMask, sustained);
}

JNIEXPORT jint JNICALL
Java_dev_elden_launcher_engine_NativeBridge_startRuntime(JNIEnv*, jobject, jstring edition, jstring gamePath, jobject surface) {
    LOGI("startRuntime requested");
    return -1; // runtime libraries not linked in this skeleton build
}

JNIEXPORT void JNICALL
Java_dev_elden_launcher_engine_NativeBridge_stopRuntime(JNIEnv*, jobject) {
    LOGI("stopRuntime");
}

JNIEXPORT jfloatArray JNICALL
Java_dev_elden_launcher_engine_NativeBridge_pollFrameStats(JNIEnv* env, jobject) {
    jfloatArray arr = env->NewFloatArray(2);
    const float stats[2] = {0.0f, 0.0f};
    env->SetFloatArrayRegion(arr, 0, 2, stats);
    return arr;
}

} // extern "C"
