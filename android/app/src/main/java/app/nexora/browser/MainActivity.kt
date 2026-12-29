package app.nexora.browser

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.view.inputmethod.EditorInfo

class MainActivity : Activity() {
    private lateinit var web: WebView
    private lateinit var address: EditText
    private fun open(input: String) {
        val value = input.trim()
        if (value.isEmpty()) return
        val url = if (value.contains(" ") || !value.contains(".")) {
            "https://www.google.com/search?q=" + java.net.URLEncoder.encode(value, "UTF-8")
        } else if (!value.startsWith("http://") && !value.startsWith("https://")) "https://$value" else value
        address.setText(url)
        web.loadUrl(url)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(12, 12, 12, 0) }
        val bar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        address = EditText(this).apply {
            singleLine = true; hint = "Search or enter address"; imeOptions = EditorInfo.IME_ACTION_GO
            setText("https://www.google.com")
            setOnEditorActionListener { _, action, _ -> if (action == EditorInfo.IME_ACTION_GO) { open(text.toString()); true } else false }
        }
        val go = TextView(this).apply { text = " GO "; textSize = 16f; setPadding(12, 16, 12, 16); setOnClickListener { open(address.text.toString()) } }
        bar.addView(address, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)); bar.addView(go)
        web = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadsImagesAutomatically = true
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
        }
        root.addView(bar)
        root.addView(web, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(root)
        if (savedInstanceState == null) web.loadUrl("https://www.google.com") else web.restoreState(savedInstanceState)
    }
    override fun onSaveInstanceState(outState: Bundle) { web.saveState(outState); super.onSaveInstanceState(outState) }
    override fun onBackPressed() { if (web.canGoBack()) web.goBack() else super.onBackPressed() }
    override fun onDestroy() { web.destroy(); super.onDestroy() }
}
