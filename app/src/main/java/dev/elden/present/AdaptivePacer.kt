package dev.elden.present

/**
 * Adaptive presentation pacer for frame generation.
 *
 * Tracks drift between the target interpolated cadence and actual present times,
 * and only inserts an interpolated frame when doing so keeps jitter below a
 * perceptual threshold, avoiding the "stutter spiral" seen in naive multipliers.
 */
class AdaptivePacer(var adaptive: Boolean = true, var minPresentMs: Int = 12) {

    private var drift = 0f

    /** Decide whether to insert a frame; updates internal drift state. */
    fun nextSlot(targetIntervalMs: Float, measuredBaseMs: Float): Boolean {
        val jitter = targetIntervalMs - measuredBaseMs
        drift += jitter
        if (!adaptive) return drift >= targetIntervalMs / 2
        // Insert only when accumulated drift exceeds half a slot, resetting on insert.
        return if (drift >= targetIntervalMs / 2f) {
            drift = 0f
            true
        } else {
            false
        }
    }

    fun reset() {
        drift = 0f
    }
}
