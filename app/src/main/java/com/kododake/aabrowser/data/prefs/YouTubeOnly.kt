/*
 * AA Tube — YouTube-only fork of AABrowser (https://github.com/kododake/AABrowser), GPLv3.
 */
package com.kododake.aabrowser.data.prefs

import android.net.Uri

/** The only sites AA Tube will open: YouTube, YouTube Music and the Google sign-in pages they need. */
object YouTubeOnly {
    private val ALLOWED = listOf(
        "youtube.com", "youtu.be", "youtube-nocookie.com",
        "accounts.google.com", "accounts.google.co.id", "myaccount.google.com",
        "consent.google.com", "www.google.com", "google.com"
    )

    fun isAllowedHost(host: String?): Boolean {
        val h = host?.lowercase()?.trimEnd('.') ?: return false
        return ALLOWED.any { h == it || h.endsWith(".$it") }
    }

    fun isAllowed(uri: Uri?): Boolean {
        if (uri == null) return false
        return when (uri.scheme?.lowercase()) {
            "http", "https" -> isAllowedHost(uri.host)
            "about", "file", "data", "javascript", "blob" -> true
            else -> false
        }
    }
}
