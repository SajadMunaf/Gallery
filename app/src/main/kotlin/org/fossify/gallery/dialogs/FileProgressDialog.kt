package org.fossify.gallery.dialogs

import android.app.Activity
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.appcompat.app.AlertDialog
import org.fossify.commons.extensions.getAlertDialogBuilder
import org.fossify.commons.extensions.setupDialogStuff
import org.fossify.commons.views.MyTextView

private const val MIN_FILES_FOR_PROGRESS = 10

// Shows how far a long batch of file operations got. Small batches are done before it could be read.
// Closing it only hides it, the work goes on.
class FileProgressDialog(private val activity: Activity, private val titleId: Int) {
    private var dialog: AlertDialog? = null
    private var progressBar: ProgressBar? = null
    private var counter: MyTextView? = null
    private var wasShown = false

    // can be called from any thread
    fun update(done: Int, total: Int) {
        activity.runOnUiThread {
            if (activity.isDestroyed || activity.isFinishing) {
                return@runOnUiThread
            }

            if (done >= total) {
                dialog?.dismiss()
                dialog = null
                return@runOnUiThread
            }

            if (!wasShown && total >= MIN_FILES_FOR_PROGRESS) {
                show(total)
            }

            progressBar?.progress = done
            counter?.text = "$done / $total"
        }
    }

    private fun show(total: Int) {
        wasShown = true
        val padding = (activity.resources.displayMetrics.density * 24).toInt()
        val bar = ProgressBar(activity, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = total
        }

        val text = MyTextView(activity).apply {
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val view = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, 0)
            addView(bar, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
            addView(text, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        }

        progressBar = bar
        counter = text
        activity.setupDialogStuff(view, activity.getAlertDialogBuilder(), titleId) {
            dialog = it
        }
    }
}
