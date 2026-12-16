package com.junkfood.seal.util

import java.net.URI
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

/** Pinterest-specific handling for pins that expose an image instead of video formats. */
object PinterestSupport {
    private const val SHORT_HOST = "pin.it"

    private val pinterestHost =
        Regex("(^|\\.)pinterest\\.(com|fr|de|ch|jp|cl|ca|it|co\\.uk|nz|ru|com\\.au|at|pt|co\\.kr|es|com\\.mx|dk|ph|th|com\\.uy|co|nl|info|kr|ie|vn|com\\.vn|ec|mx|in|pe|co\\.at|hu|co\\.in|co\\.nz|id|com\\.ec|com\\.py|tw|be|uk|com\\.bo|com\\.pe)$", RegexOption.IGNORE_CASE)

    fun isPinterestUrl(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        return runCatching {
                URI(url).host?.trimEnd('.')?.let {
                    it.equals(SHORT_HOST, ignoreCase = true) || pinterestHost.matches(it)
                } == true
            }
            .getOrDefault(false)
    }

    fun isShortUrl(url: String?): Boolean =
        runCatching { URI(url ?: return false).host.equals(SHORT_HOST, ignoreCase = true) }
            .getOrDefault(false)

    /** Extracts Pinterest's canonical pin path from a redirect to its login gate. */
    fun canonicalUrlFromRedirect(url: String): String? {
        val uri = runCatching { URI(url) }.getOrNull() ?: return null
        val path = uri.path.orEmpty()
        if (pinterestHost.matches(uri.host?.trimEnd('.') ?: "") && path.startsWith("/pin/")) {
            return "https://www.pinterest.com$path"
        }

        val next =
            uri.rawQuery
                ?.split('&')
                ?.firstOrNull { it.substringBefore('=').equals("next", ignoreCase = true) }
                ?.substringAfter('=', "")
                ?.takeIf { it.isNotEmpty() }
                ?.let { URLDecoder.decode(it, StandardCharsets.UTF_8) }
        return next?.let(::canonicalUrlFromRedirect)
    }

    fun isImageOnlyPin(videoInfo: VideoInfo): Boolean =
        isPinterestUrl(videoInfo.originalUrl ?: videoInfo.webpageUrl) &&
            videoInfo.formats.orEmpty().none { it.containsVideo() } &&
            !videoInfo.thumbnail.isNullOrBlank()
}
