
package com.upazilaexpress.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var webView: WebView? = null
    private lateinit var root: LinearLayout

    private val green = Color.rgb(0, 105, 65)
    private val red = Color.rgb(220, 35, 45)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        webView?.destroy()
        webView = null

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 30, 25, 30)
            background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(Color.WHITE, Color.rgb(235, 248, 240))
            )
        }

        val title = TextView(this).apply {
            text = "UPAZILA EXPRESS"
            textSize = 30f
            setTextColor(green)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        root.addView(
            title,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                75
            )
        )

        val subtitle = TextView(this).apply {
            text = "জীবননগরের সকল সেবা এক জায়গায়"
            textSize = 17f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 5, 0, 35)
        }

        root.addView(subtitle)

        addPanelButton("🛍 Customer Panel", green) {
            openPanel("https://jbexpress.vercel.app/")
        }

        addPanelButton("🛵 Rider Panel", red) {
            openPanel("https://jbexpress.vercel.app/rider.html")
        }

        addPanelButton("🔐 Admin Panel", green) {
            openPanel("https://jbexpress.vercel.app/admin.html")
        }

        val footer = TextView(this).apply {
            text = "Powered by UPAZILA EXPRESS"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 0)
        }

        root.addView(footer)

        setContentView(root)
    }

    private fun addPanelButton(
        label: String,
        color: Int,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 17f
            setTextColor(Color.WHITE)
            isAllCaps = false
            background = GradientDrawable().apply {
                setColor(color)
                cornerRadius = 22f
            }
            setPadding(12, 14, 12, 14)
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            62
        )

        params.setMargins(0, 10, 0, 10)
        root.addView(button, params)
    }

    private fun openPanel(url: String) {
        val web = WebView(this)

        web.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
            mixedContentMode =
                WebSettings.MIXED_CONTENT_NEVER_ALLOW
        }

        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()

        webView = web
        setContentView(web)
        web.loadUrl(url)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val web = webView

        if (web != null && web.canGoBack()) {
            web.goBack()
        } else if (web != null) {
            showHome()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        webView?.destroy()
        super.onDestroy()
    }
}
