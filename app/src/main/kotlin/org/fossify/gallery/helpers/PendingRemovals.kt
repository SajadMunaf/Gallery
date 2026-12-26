package org.fossify.gallery.helpers

import android.os.SystemClock
import java.util.concurrent.ConcurrentHashMap

// Paths that are being deleted or hidden right now. A folder scan can still find the old files
// until the operation finishes, so loaded lists leave them out in the meantime.
object PendingRemovals {
    // some permission dialogs never report back when cancelled, so entries also expire on their own
    private const val TIMEOUT_MS = 120_000L

    private val paths = ConcurrentHashMap<String, Long>()

    fun add(newPaths: Collection<String>) {
        val now = SystemClock.elapsedRealtime()
        newPaths.forEach { paths[it] = now }
    }

    fun remove(oldPaths: Collection<String>) {
        oldPaths.forEach { paths.remove(it) }
    }

    fun isEmpty() = paths.isEmpty()

    fun contains(path: String): Boolean {
        val addedAt = paths[path] ?: return false
        return if (SystemClock.elapsedRealtime() - addedAt > TIMEOUT_MS) {
            paths.remove(path)
            false
        } else {
            true
        }
    }
}
