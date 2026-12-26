package org.fossify.gallery.interfaces

import org.fossify.commons.models.FileDirItem
import org.fossify.gallery.models.ThumbnailItem

interface MediaOperationsListener {
    fun refreshItems()

    fun tryDeleteFiles(fileDirItems: ArrayList<FileDirItem>, skipRecycleBin: Boolean)

    fun selectedPaths(paths: ArrayList<String>)

    fun updateMediaGridDecoration(media: ArrayList<ThumbnailItem>)

    // the files left the grid, drop them from the screen's own list too
    fun forgetPaths(paths: Set<String>) {}
}
