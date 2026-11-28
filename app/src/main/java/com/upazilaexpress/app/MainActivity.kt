
package com.upazilaexpress.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color

class MainActivity : Activity() {

    private lateinit var webView: WebView
    private lateinit var homeLayout: LinearLayout

    private val customerUrl = "https://jbexpress.vercel.app/"
    private val riderUrl = "https://jbexpress.pages.dev/rider.html"
    private val adminUrl = "https://jbexpress.pages.dev/admin.html"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
            mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
        }

        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()

        createHomePage()

        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState)
        }
    }

    private fun createHomePage() {
        homeLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(245, 250, 247))
        }

        val title = TextView(this).apply {
            text = "UPAZILA EXPRESS"
            textSize = 27f
            setTextColor(Color.rgb(8, 115, 79))
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 10)
        }

        val subtitle = TextView(this).apply {
            text = "জীবননগরের সকল সেবা এক জায়গায়"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 35)
        }

        homeLayout.addView(title)
        homeLayout.addView(subtitle)

        addPanelButton("🛍 CUSTOMER PANEL", customerUrl)
        addPanelButton("🏍 RIDER PANEL", riderUrl)
        addPanelButton("🔐 ADMIN PANEL", adminUrl)

        val footer = TextView(this).apply {
            text = "UPAZILA EXPRESS | জীবননগর"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 40, 0, 0)
        }

        homeLayout.addView(footer)
        setContentView(homeLayout)
    }

    private fun addPanelButton(label: String, url: String) {
        val button = Button(this).apply {
            text = label
            textSize = 16f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(8, 115, 79))
            isAllCaps = false
            setOnClickListener {
                webView.loadUrl(url)
                setContentView(webView)
            }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            65
        )

        params.setMargins(0, 10, 0, 10)
        homeLayout.addView(button, params)
    }

    override fun onBackPressed() {
        if (this::webView.isInitialized &&
            webView.parent != null &&
            webView.canGoBack()
        ) {
            webView.goBack()
        } else if (this::webView.isInitialized &&
                   webView.parent != null) {
            setContentView(homeLayout)
        } else {
            super.onBackPressed()
        }
    }
}
