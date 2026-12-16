package com.junkfood.seal.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PinterestSupportTest {
    @Test
    fun recognizesPinterestPinDomains() {
        assertTrue(PinterestSupport.isPinterestUrl("https://www.pinterest.com/pin/123456789/"))
        assertTrue(PinterestSupport.isPinterestUrl("https://pinterest.co.uk/pin/123456789/"))
        assertFalse(PinterestSupport.isPinterestUrl("https://example.com/pin/123456789/"))
        assertFalse(PinterestSupport.isPinterestUrl("not a url"))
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
