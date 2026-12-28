package com.sargarus.aiweb

import android.content.ComponentCallbacks2
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WebViewMemoryPolicyTest {
    @Test
    fun ignoresNormalAndLowRunningPressure() {
        assertFalse(shouldClearWebViewMemoryCache(ComponentCallbacks2.TRIM_MEMORY_COMPLETE - 100))
        assertFalse(shouldClearWebViewMemoryCache(ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW))
    }

    @Test
    fun clearsOnlyAtCriticalPressureOrAbove() {
        assertTrue(shouldClearWebViewMemoryCache(ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL))
        assertTrue(shouldClearWebViewMemoryCache(ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN))
        assertTrue(shouldClearWebViewMemoryCache(ComponentCallbacks2.TRIM_MEMORY_COMPLETE))
    }
}
