package dev.elden.launcher.engine

import dev.elden.launcher.settings.CpuTuning
import dev.elden.launcher.settings.FrameGenConfig
import dev.elden.present.AdaptivePacer

/**
 * Hosts the frame generation pipeline on top of the native runtime surface.
 *
 * Strategy: the runtime presents at its native cadence; the frame-gen compositor
 * interpolates additional frames using motion-vector data, paced by
 * [AdaptivePacer] to avoid judder when base frame time fluctuates.
 */
class FrameGenerationEngine {

    private val pacer = AdaptivePacer()

    fun configure(config: FrameGenConfig) {
        pacer.minPresentMs = config.minPresentMs
        pacer.adaptive = config.adaptivePacing
    }

    /**
     * Called each present tick with the measured base frame time (ms).
     * Returns true if an interpolated frame should be inserted this tick.
     */
    fun shouldInsertInterpolatedFrame(baseFrameMs: Float, config: FrameGenConfig): Boolean {
        if (!config.enabled || config.quality == dev.elden.launcher.settings.FrameGenQuality.Off) return false
        val targetInterval = (baseFrameMs * config.multiplier)
        val slot = pacer.nextSlot(targetInterval, baseFrameMs)
        if (config.autoDisableOnDrops && baseFrameMs > 40f) return false
        return slot
    }
}
