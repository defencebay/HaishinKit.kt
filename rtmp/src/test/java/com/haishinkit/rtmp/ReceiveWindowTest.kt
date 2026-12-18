package com.haishinkit.rtmp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ReceiveWindowTest {
    @Test
    fun acknowledgesCumulativeReadsAndWindowChanges() {
        val window = ReceiveWindow()
        assertNull(window.acknowledge(3073))
        window.size = 4096
        assertNull(window.acknowledge(4095))
        assertEquals(4096, window.acknowledge(4096))
        assertEquals(13312, window.acknowledge(13312))
        assertNull(window.acknowledge(13312))
        window.size = 512
        assertEquals(13824, window.acknowledge(13824))
    }

    @Test
    fun wrapsOnlyTheWireValue() {
        val window = ReceiveWindow()
        window.size = 256
        assertEquals(-1, window.acknowledge(0xffffffffL))
        assertNull(window.acknowledge(0x100000000L))
        assertEquals(255, window.acknowledge(0x1000000ffL))
    }
}
