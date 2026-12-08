
package com.youdownlite.app

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private var english = false
    private lateinit var link: EditText
    private lateinit var status: TextView
    private lateinit var download: Button
    private lateinit var language: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val shared = if (intent?.action == Intent.ACTION_SEND)
            intent.getStringExtra(Intent.EXTRA_TEXT) else null

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(0xFF101820.toInt())
        }

        language = Button(this)
        language.setOnClickListener {
            english = !english
            updateLanguage()
        }
        layout.addView(language)

        val title = TextView(this).apply {
            text = "You Down Lite"
            textSize = 30f
            gravity = Gravity.CENTER
            setTextColor(-1)
            setPadding(0, 30, 0, 30)
        }
        layout.addView(title)

        link = EditText(this).apply {
            hint = "Paste video link here"
            setTextColor(-1)
            setHintTextColor(0xFFAAAAAA.toInt())
            setPadding(16, 16, 16, 16)
            setBackgroundColor(0xFF263746.toInt())
        }
        layout.addView(link, fullWidth())

        download = Button(this)
        download.setOnClickListener { startDownload() }
        layout.addView(download, fullWidth())

        status = TextView(this).apply {
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(0xFFFFD166.toInt())
            setPadding(0, 25, 0, 0)
        }
        layout.addView(status, fullWidth())

        setContentView(layout)

        if (!shared.isNullOrBlank()) link.setText(shared)
        updateLanguage()
    }

    private fun fullWidth() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun updateLanguage() {
        language.text = if (english) "العربية" else "English"
        link.hint = if (english) "Paste permitted media URL" else "الصق رابط ملف الفيديو المسموح"
        download.text = if (english) "Download" else "تنزيل"
        status.text = if (english) "Ready" else "جاهز للتنزيل"
    }

    private fun startDownload() {
        val uri = Uri.parse(link.text.toString().trim())
        val host = uri.host?.lowercase() ?: ""

        if (host == "youtube.com" ||
            host.endsWith(".youtube.com") ||
            host == "youtu.be") {
            status.text = if (english)
                "Use YouTube's official download options."
            else "استخدم خيارات التنزيل الرسمية من YouTube."
            return
        }

        if ((uri.scheme != "https" && uri.scheme != "http") || host.isBlank()) {
            status.text = if (english) "Invalid link" else "الرابط غير صحيح"
            return
        }

        try {
            val request = DownloadManager.Request(uri)
                .setTitle("You Down Lite")
                .setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                )
                .setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    "YouDownLite_${System.currentTimeMillis()}.mp4"
                )

            val manager = getSystemService(
                Context.DOWNLOAD_SERVICE
            ) as DownloadManager

            manager.enqueue(request)
            status.text = if (english)
                "Download started"
            else "بدأ التنزيل"
        } catch (e: Exception) {
            status.text = if (english) "Download failed" else "فشل التنزيل"
        }
    }
}
