package com.hashim.khudhuanni.twa

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.parseColor("#0F4C3A")

        webView = WebView(this)
        setContentView(webView)

        val settings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.databaseEnabled = true
        settings.allowFileAccess = true
        settings.allowContentAccess = true
        @Suppress("DEPRECATION")
        settings.allowFileAccessFromFileURLs = true
        @Suppress("DEPRECATION")
        settings.allowUniversalAccessFromFileURLs = true
        settings.cacheMode = WebSettings.LOAD_DEFAULT
        settings.mediaPlaybackRequiresUserGesture = false
        settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE

        webView.setBackgroundColor(Color.parseColor("#0F4C3A"))

        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url ?: return false
                val scheme = url.scheme ?: return false
                return if (scheme == "file" || scheme == "about" || scheme == "data" || scheme == "blob") {
                    false
                } else {
                    try {
                        startActivity(Intent(Intent.ACTION_VIEW, url))
                    } catch (_: Exception) {
                    }
                    true
                }
            }
        }

        webView.webChromeClient = WebChromeClient()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        
        webView.addJavascriptInterface(object {
            @JavascriptInterface
            fun closeApp() {
                runOnUiThread { finishAffinity() }
            }
        }, "AndroidBridge")

        webView.loadUrl("file:///android_asset/www/index.html")
        checkForUpdatesInBackground()
    }

    private fun checkForUpdatesInBackground() {
        Thread {
            try {
                val apiUrl = URL("https://api.github.com/repos/hashim4120932-svg/khudhu-anni-app/releases/latest")
                val conn = apiUrl.openConnection() as HttpURLConnection
                conn.connectTimeout = 5000
                conn.readTimeout = 5000
                conn.setRequestProperty("Accept", "application/vnd.github+json")
                if (conn.responseCode == 200) {
                    val body = conn.inputStream.bufferedReader().use { it.readText() }
                    val json = JSONObject(body)
                    val latestTag = json.optString("tag_name", "").trim()
                    val installedVer = try { packageManager.getPackageInfo(packageName, 0).versionName ?: "1.6.3" } catch (_: Exception) { "1.6.3" }
            if (latestTag.isNotEmpty() && isNewerTag(latestTag, "v$installedVer")) {
                        val assets = json.optJSONArray("assets")
                        var downloadUrl = "https://github.com/hashim4120932-svg/khudhu-anni-app/releases/latest"
                        if (assets != null) {
                            for (i in 0 until assets.length()) {
                                val asset = assets.getJSONObject(i)
                                val name = asset.optString("name", "")
                                if (name.endsWith(".apk")) {
                                    downloadUrl = asset.optString("browser_download_url", downloadUrl)
                                    break
                                }
                            }
                        }
                        runOnUiThread {
                            if (!isFinishing && !isDestroyed) {
                                AlertDialog.Builder(this@MainActivity)
                                    .setTitle("تحديث جديد متاح ($latestTag)")
                                    .setMessage("يتوفر إصدار أحدث من تطبيق خُذُوا عَنِّي مَنَاسِكَكُمْ. هل ترغب في تحميله وتثبيته الآن؟")
                                    .setPositiveButton("تحميل التحديث") { _, _ ->
                                        try {
                                            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(downloadUrl)))
                                        } catch (_: Exception) {
                                        }
                                    }
                                    .setNegativeButton("لاحقًا", null)
                                    .show()
                            }
                        }
                    }
                }
                conn.disconnect()
            } catch (_: Exception) {
                // Offline or unreachable: stay silent
            }
        }.start()
    }

    private fun isNewerTag(latest: String, current: String): Boolean {
        val a = latest.removePrefix("v").removePrefix("V").split(".").map { it.toIntOrNull() ?: 0 }
        val b = current.removePrefix("v").removePrefix("V").split(".").map { it.toIntOrNull() ?: 0 }
        val n = maxOf(a.size, b.size)
        for (i in 0 until n) {
            val av = if (i < a.size) a[i] else 0
            val bv = if (i < b.size) b[i] else 0
            if (av != bv) return av > bv
        }
        return false
    }
}
