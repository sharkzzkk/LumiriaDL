package com.junkfood.seal.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PinterestSupportTest {
    @Test
    fun recognizesPinterestPinDomains() {
        assertTrue(PinterestSupport.isPinterestUrl("https://www.pinterest.com/pin/123456789/"))
        assertTrue(PinterestSupport.isPinterestUrl("https://pinterest.co.uk/pin/123456789/"))
        assertTrue(PinterestSupport.isPinterestUrl("https://pin.it/6ShrKHcmW"))
        assertFalse(PinterestSupport.isPinterestUrl("https://example.com/pin/123456789/"))
        assertFalse(PinterestSupport.isPinterestUrl("not a url"))
    }

    @Test
    fun extractsPinFromPinterestLoginRedirect() {
        val redirect =
            "https://www.pinterest.com/login/?next=%2Fpin%2F761671355720830200%2Fsent%2F%3Finvite_code%3Dabc"

        assertEquals(
            "https://www.pinterest.com/pin/761671355720830200/sent/",
            PinterestSupport.canonicalUrlFromRedirect(redirect),
        )
    }

    @Test
    fun detectsImageOnlyPinWhenExtractorHasNoVideoFormat() {
        val imagePin =
            VideoInfo(
                originalUrl = "https://www.pinterest.com/pin/123456789/",
                thumbnail = "https://i.pinimg.com/originals/example.jpg",
                formats = emptyList(),
            )
        val videoPin =
            imagePin.copy(
                formats = listOf(Format(formatId = "720p", vcodec = "h264", acodec = "none"))
            )

        assertTrue(PinterestSupport.isImageOnlyPin(imagePin))
        assertFalse(PinterestSupport.isImageOnlyPin(videoPin))
    }
}
