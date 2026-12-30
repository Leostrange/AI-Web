package com.sargarus.aiweb

/**
 * Pure Kotlin aggregation for frame-pacing measurements.
 *
 * The collector is deliberately separate from WebView configuration: measuring
 * a renderer must not change GPU policy, Chromium flags, or page behavior.
 */
internal object PerformanceMetrics {
    private const val NANOS_PER_SECOND = 1_000_000_000.0
    private const val FRAME_BUDGET_60_HZ_NS = 16_666_667L
    private const val SEVERE_FRAME_NS = 33_333_334L

    data class FrameSummary(
        val sampleCount: Int,
        val averageFrameMs: Double,
        val p95FrameMs: Double,
        val estimatedFps: Double,
        val overBudgetFrames: Int,
        val severeJankFrames: Int
    )

    fun summarizeFrameIntervals(intervalsNanos: List<Long>): FrameSummary? {
        val samples = intervalsNanos.filter { it > 0L }.sorted()
        if (samples.isEmpty()) return null

        val average = samples.average()
        val p95Index = ((samples.size - 1) * 0.95).toInt().coerceIn(0, samples.lastIndex)
        return FrameSummary(
            sampleCount = samples.size,
            averageFrameMs = average / 1_000_000.0,
            p95FrameMs = samples[p95Index] / 1_000_000.0,
            estimatedFps = NANOS_PER_SECOND / average,
            overBudgetFrames = samples.count { it > FRAME_BUDGET_60_HZ_NS },
            severeJankFrames = samples.count { it > SEVERE_FRAME_NS }
        )
    }
}
