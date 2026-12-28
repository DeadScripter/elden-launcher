package dev.elden.launcher.engine

/**
 * Dynamic resolution governor driven by measured GPU frame times.
 *
 * Hysteresis band prevents resolution thrash: the scale only steps once per
 * [settleTicks] frames and only after the average frame time crosses the
 * band edges. Integrates with the frame-gen engine — when interpolation is
 * active the governor targets the *base* cadence so interpolated output stays smooth.
 */
class DynamicResolutionGovernor(
    private val minScale: Float = 0.5f,
    private val maxScale: Float = 1.0f,
    private val targetFrameMs: Float = 16.7f,
    private val settleTicks: Int = 45,
) {

    var currentScale: Float = 1.0f
        private set

    private var tickCount = 0
    private var frameTimeAccum = 0f

    private val upperBand = targetFrameMs * 1.12f
    private val lowerBand = targetFrameMs * 0.92f

    /** Feed one measured base-frame time (ms); returns new scale (only when changed). */
    fun onFrame(baseFrameMs: Float): Float? {
        frameTimeAccum += baseFrameMs
        tickCount++
        if (tickCount < settleTicks) return null
        val avg = frameTimeAccum / tickCount
        frameTimeAccum = 0f
        tickCount = 0

        val next = when {
            avg > upperBand -> (currentScale - 0.05f).coerceAtLeast(minScale)
            avg < lowerBand -> (currentScale + 0.05f).coerceAtMost(maxScale)
            else -> currentScale
        }
        return if (next != currentScale) {
            currentScale = next
            next
        } else null
    }

    fun reset(scale: Float = 1.0f) {
        currentScale = scale.coerceIn(minScale, maxScale)
        tickCount = 0
        frameTimeAccum = 0f
    }
}
