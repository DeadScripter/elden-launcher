package dev.elden.launcher.engine

/**
 * JNI bridge into the native runtime layer (`libelden_launcher_jni.so`).
 *
 * Native methods are resolved from the combined runtime library built per
 * `app/src/main/cpp/RUNTIME_INTEGRATION.md`.
 */
object NativeBridge {

    init {
        System.loadLibrary("elden_launcher_jni")
    }

    // --- graphics / framegen tuning -------------------------------------------------
    external fun setGraphicsProfile(profileId: Int)
    external fun setResolutionScale(scale: Float)
    external fun setAnisotropy(level: Int)
    external fun configureFrameGeneration(enabled: Boolean, multiplier: Int, quality: Int)

    // --- cpu tuning -----------------------------------------------------------------
    external fun applyCpuTuning(affinityMask: Long, sustainedPerf: Boolean)

    // --- runtime lifecycle ----------------------------------------------------------
    external fun startRuntime(edition: String, gamePath: String, surface: Any): Int
    external fun stopRuntime()
    external fun pollFrameStats(): FloatArray
}
