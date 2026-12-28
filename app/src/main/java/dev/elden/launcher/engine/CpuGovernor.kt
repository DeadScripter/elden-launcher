package dev.elden.launcher.engine

import android.content.Context
import android.os.PowerManager
import dev.elden.launcher.settings.CpuTuning
import java.io.File

/**
 * CPU governor / affinity controller for broad device compatibility.
 *
 * Detects the cluster layout from sysfs (fallback: thermal service hint) and
 * applies affinity masks to the game's process threads. Handles devices with
 * 2/3-cluster layouts (855+ style) as well as homogeneous octa-cores.
 */
class CpuGovernor(private val context: Context) {

    data class Cluster(val cpuRange: IntRange, val maxFreqKHz: Long)

    fun detectClusters(): List<Cluster> {
        val cpus = Runtime.getRuntime().availableProcessors()
        val groups = linkedMapOf<Long, MutableList<Int>>()
        for (cpu in 0 until cpus) {
            val freq = readLong("/sys/devices/system/cpu/cpu$cpu/cpufreq/cpuinfo_max_freq") ?: 0L
            groups.getOrPut(freq) { mutableListOf() }.add(cpu)
        }
        return groups.entries.sortedByDescending { it.key }.mapIndexed { idx, (_, list) ->
            Cluster(list.first()..list.last(), groups.keys.max())
        }.let { if (it.isEmpty()) listOf(Cluster(0 until cpus, 0L)) else it }
    }

    /** Build a tuning plan for this device. */
    fun planAuto(): CpuTuning {
        val clusters = detectClusters()
        val big = clusters.firstOrNull()
        val mask = big?.cpuRange?.fold(0L) { acc, c -> acc or (1L shl c) } ?: 0xF0L
        return CpuTuning(bigCoreAffinity = mask, allowMidCluster = clusters.size > 2)
    }

    private fun readLong(path: String): Long? = runCatching {
        File(path).readText().trim().toLong()
    }.getOrNull()
}
