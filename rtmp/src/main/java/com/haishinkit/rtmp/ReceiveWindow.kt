package com.haishinkit.rtmp

/** The wire counter wraps at 32 bits. Keep absolute offsets for window comparisons. */
internal class ReceiveWindow {
    var size: Long = 0
    private var acknowledged = 0L

    fun acknowledge(totalBytes: Long): Int? {
        if (size <= 0 || totalBytes - acknowledged < size) return null
        acknowledged = totalBytes
        return totalBytes.toInt()
    }
}
