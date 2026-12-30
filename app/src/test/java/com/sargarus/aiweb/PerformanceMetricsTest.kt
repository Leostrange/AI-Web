package com.sargarus.aiweb

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PerformanceMetricsTest {
    @Test
    fun returnsNullWhenThereAreNoPositiveFrameIntervals() {
        assertNull(PerformanceMetrics.summarizeFrameIntervals(emptyList()))
        assertNull(PerformanceMetrics.summarizeFrameIntervals(listOf(0L, -1L)))
    }

    @Test
    fun summarizesStableSixtyHertzFrames() {
        val frame = 16_000_000L
        val result = PerformanceMetrics.summarizeFrameIntervals(List(100) { frame })!!

        assertEquals(100, result.sampleCount)
        assertEquals(16.0, result.averageFrameMs, 0.001)
        assertEquals(16.0, result.p95FrameMs, 0.001)
        assertEquals(62.5, result.estimatedFps, 0.01)
        assertEquals(0, result.overBudgetFrames)
        assertEquals(0, result.severeJankFrames)
    }

    @Test
    fun countsDroppedAndSeverelyDelayedFrames() {
        val result = PerformanceMetrics.summarizeFrameIntervals(
            listOf(16_000_000L, 20_000_000L, 40_000_000L, 50_000_000L)
        )!!

        assertEquals(3, result.overBudgetFrames)
        assertEquals(2, result.severeJankFrames)
        assertEquals(40.0, result.p95FrameMs, 0.001)
    }
}
