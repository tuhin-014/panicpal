package com.panicpal.util

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.panicpal.data.db.entity.PanicEntry
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object CsvExporter {
    fun exportAndShare(context: Context, entries: List<PanicEntry>) {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        val sb = StringBuilder()
        sb.appendLine("Date,Intensity,Duration (min),Triggers,Techniques,Notes")
        entries.forEach { e ->
            sb.appendLine("${sdf.format(Date(e.timestamp))},${e.intensity},${e.durationMinutes},\"${e.triggerTags}\",\"${e.techniquesUsed}\",\"${e.notes}\"")
        }
        val file = File(context.cacheDir, "panicpal_journal.csv")
        file.writeText(sb.toString())

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Export Journal"))
    }
}
