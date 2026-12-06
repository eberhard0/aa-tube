/*
 * AA Tube — YouTube-only fork of AABrowser (https://github.com/kododake/AABrowser), GPLv3.
 */
package com.kododake.aabrowser.signin

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.webkit.CookieManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.kododake.aabrowser.MainActivity
import org.json.JSONArray
import org.json.JSONObject
import org.mozilla.geckoview.GeckoResult
import org.mozilla.geckoview.GeckoRuntime
import org.mozilla.geckoview.GeckoRuntimeSettings
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoView
import org.mozilla.geckoview.WebExtension

/**
 * Google refuses sign-in inside Android's WebView ("This browser or app may not be secure").
 * This screen signs in with Firefox's engine (GeckoView), which Google accepts, then copies the
 * Google/YouTube cookies into the WebView that AA Tube plays YouTube in.
 */
class GoogleSignInActivity : Activity() {

    companion object {
        const val EXTRA_CONTINUE = "continue"
        private const val EXT_ID = "cookies@aatube.eberhard"
        private const val EXT_URL = "resource://android/assets/cookiebridge/"
        private const val DEFAULT_CONTINUE = "https://m.youtube.com/"
        private var runtime: GeckoRuntime? = null

        private fun runtime(c: Context): GeckoRuntime = runtime ?: GeckoRuntime.create(
            c.applicationContext,
            GeckoRuntimeSettings.Builder().consoleOutput(false).build(),
        ).also { runtime = it }

        private val SIGN_IN_PATHS = listOf("/servicelogin", "/signin", "/v3/signin", "/accountchooser", "/addsession", "/interactivelogin")

        /** True for the Google sign-in pages that WebView can't get through. */
        fun isSignInUrl(uri: Uri?): Boolean {
            if (uri == null) return false
            if (uri.host?.lowercase() != "accounts.google.com") return false
            val path = uri.path?.lowercase().orEmpty()
            return SIGN_IN_PATHS.any { path.startsWith(it) }
        }

        fun start(from: Context, continueUrl: String?) {
            val target = continueUrl?.takeIf {
                Uri.parse(it).host?.lowercase()?.let { h -> h == "youtube.com" || h.endsWith(".youtube.com") } == true
            } ?: DEFAULT_CONTINUE
            from.startActivity(
                Intent(from, GoogleSignInActivity::class.java)
                    .putExtra(EXTRA_CONTINUE, target)
                    .addFlags(if (from is Activity) 0 else Intent.FLAG_ACTIVITY_NEW_TASK),
            )
        }
    }

    private var session: GeckoSession? = null
    private var latest: JSONArray? = null
    private var finished = false
    private lateinit var status: TextView
    private lateinit var doneButton: Button
    private lateinit var continueUrl: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        continueUrl = intent.getStringExtra(EXTRA_CONTINUE) ?: DEFAULT_CONTINUE

        val dp = resources.displayMetrics.density
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#16161A"))
            fitsSystemWindows = true
        }
        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding((12 * dp).toInt(), (8 * dp).toInt(), (12 * dp).toInt(), (8 * dp).toInt())
        }
        val title = TextView(this).apply {
            text = "Sign in to YouTube"
            setTextColor(Color.WHITE)
            textSize = 18f
        }
        status = TextView(this).apply {
            text = "Secure sign-in (Firefox engine). Log in with your Google account."
            setTextColor(Color.parseColor("#B0B0B8"))
            textSize = 13f
        }
        val texts = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(title)
            addView(status)
        }
        doneButton = Button(this).apply {
            text = "Done"
            isEnabled = false
            setOnClickListener { finishWithLogin() }
        }
        val cancel = Button(this).apply {
            text = "Cancel"
            setOnClickListener { finish() }
        }
        bar.addView(texts, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        bar.addView(cancel)
        bar.addView(doneButton)

        val geckoView = GeckoView(this)
        root.addView(bar, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(geckoView, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(root)

        val rt = runtime(this)
        rt.webExtensionController.ensureBuiltIn(EXT_URL, EXT_ID).accept(
            { ext -> ext?.setMessageDelegate(messages, "aatube") },
            { e -> status.text = "Sign-in helper failed to start: ${e?.message}" },
        )

        val s = GeckoSession()
        s.open(rt)
        geckoView.setSession(s)
        session = s
        val ytContinue = "https://www.youtube.com/signin?action_handle_signin=true&app=m&hl=en&next=" + Uri.encode(continueUrl)
        s.loadUri(
            "https://accounts.google.com/ServiceLogin?service=youtube&uilel=3&passive=true&hl=en&continue=" +
                Uri.encode(ytContinue),
        )
    }

    private val messages = object : WebExtension.MessageDelegate {
        override fun onMessage(nativeApp: String, message: Any, sender: WebExtension.MessageSender): GeckoResult<Any>? {
            val cookies = (message as? JSONObject)?.optJSONArray("cookies") ?: return null
            latest = cookies
            onCookies(cookies)
            return null
        }
    }

    private fun has(cookies: JSONArray, domainSuffix: String, vararg names: String): Boolean {
        for (i in 0 until cookies.length()) {
            val c = cookies.optJSONObject(i) ?: continue
            val d = c.optString("domain").trimStart('.')
            if ((d == domainSuffix || d.endsWith(".$domainSuffix")) && c.optString("name") in names) return true
        }
        return false
    }

    private fun onCookies(cookies: JSONArray) {
        if (finished) return
        val google = has(cookies, "google.com", "SID", "__Secure-3PSID", "__Secure-1PSID")
        val youtube = has(cookies, "youtube.com", "SID", "__Secure-3PSID", "__Secure-1PSID")
        val ytLogin = has(cookies, "youtube.com", "LOGIN_INFO")
        doneButton.isEnabled = google || youtube
        when {
            youtube && ytLogin -> finishWithLogin()
            youtube -> status.text = "Signed in. Finishing…"
            google -> status.text = "Signed in to Google. Waiting for YouTube… (or tap Done)"
        }
    }

    private fun finishWithLogin() {
        if (finished) return
        val cookies = latest ?: return
        finished = true
        val n = copyIntoWebView(cookies)
        status.text = "Copied $n cookies. Opening YouTube…"
        startActivity(
            Intent(this, MainActivity::class.java)
                .setAction(Intent.ACTION_VIEW)
                .setData(Uri.parse(continueUrl))
                .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP),
        )
        finish()
    }

    /** Writes the cookies into WebView's cookie store; returns how many were written. */
    private fun copyIntoWebView(cookies: JSONArray): Int {
        val cm = CookieManager.getInstance()
        cm.setAcceptCookie(true)
        val now = System.currentTimeMillis() / 1000
        var n = 0
        for (i in 0 until cookies.length()) {
            val c = cookies.optJSONObject(i) ?: continue
            val name = c.optString("name")
            if (name.isEmpty()) continue
            val host = c.optString("domain").trimStart('.')
            if (host.isEmpty()) continue
            val path = c.optString("path").ifEmpty { "/" }
            val sb = StringBuilder("$name=${c.optString("value")}")
            if (!c.optBoolean("hostOnly")) sb.append("; Domain=.").append(host)
            sb.append("; Path=").append(path)
            if (c.optBoolean("secure")) sb.append("; Secure")
            if (c.optBoolean("httpOnly")) sb.append("; HttpOnly")
            val exp = c.optDouble("expirationDate", 0.0).toLong()
            if (exp > 0) sb.append("; Max-Age=").append(maxOf(0L, exp - now))
            when (c.optString("sameSite")) {
                "no_restriction" -> sb.append("; SameSite=None")
                "lax" -> sb.append("; SameSite=Lax")
                "strict" -> sb.append("; SameSite=Strict")
            }
            cm.setCookie("https://$host$path", sb.toString())
            n++
        }
        cm.flush()
        return n
    }

    override fun onDestroy() {
        session?.close()
        session = null
        super.onDestroy()
    }
}
