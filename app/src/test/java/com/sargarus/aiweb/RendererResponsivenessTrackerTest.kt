package com.sargarus.aiweb

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RendererResponsivenessTrackerTest {
    @Test
    fun countsOnlyTheFirstUnresponsiveCallbackInAnEpisode() {
        val tracker = RendererResponsivenessTracker()

        assertTrue(tracker.onUnresponsive())
        assertFalse(tracker.onUnresponsive())
        assertTrue(tracker.isUnresponsive)
    }

    @Test
    fun countsRecoveryOnlyAfterAnUnresponsiveEpisode() {
        val tracker = RendererResponsivenessTracker()

        assertFalse(tracker.onResponsive())
        assertTrue(tracker.onUnresponsive())
        assertTrue(tracker.onResponsive())
        assertFalse(tracker.onResponsive())
        assertFalse(tracker.isUnresponsive)
    }

    @Test
    fun allowsASecondEpisodeAfterRecovery() {
        val tracker = RendererResponsivenessTracker()

        assertTrue(tracker.onUnresponsive())
        assertTrue(tracker.onResponsive())
        assertTrue(tracker.onUnresponsive())
    }
}
