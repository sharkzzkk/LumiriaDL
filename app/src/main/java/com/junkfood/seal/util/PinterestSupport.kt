package com.junkfood.seal.util

import java.net.URI

/** Pinterest-specific handling for pins that expose an image instead of video formats. */
object PinterestSupport {
    private val pinterestHost =
        Regex("(^|\\.)pinterest\\.(com|fr|de|ch|jp|cl|ca|it|co\\.uk|nz|ru|com\\.au|at|pt|co\\.kr|es|com\\.mx|dk|ph|th|com\\.uy|co|nl|info|kr|ie|vn|com\\.vn|ec|mx|in|pe|co\\.at|hu|co\\.in|co\\.nz|id|com\\.ec|com\\.py|tw|be|uk|com\\.bo|com\\.pe)$", RegexOption.IGNORE_CASE)

    fun isPinterestUrl(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        return runCatching { URI(url).host?.trimEnd('.')?.let(pinterestHost::matches) == true }
            .getOrDefault(false)
    }

    fun isImageOnlyPin(videoInfo: VideoInfo): Boolean =
        isPinterestUrl(videoInfo.originalUrl ?: videoInfo.webpageUrl) &&
            videoInfo.formats.orEmpty().none { it.containsVideo() } &&
            !videoInfo.thumbnail.isNullOrBlank()
}
