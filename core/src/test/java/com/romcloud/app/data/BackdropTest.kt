package com.romcloud.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BackdropTest {

    private fun game(boxart: Boolean = false, screenshot: Boolean = false, background: Boolean = false) = Game(
        id = 1, systemId = "snes", fileName = "g.sfc", size = 1, title = "Jeu",
        hasBoxart = boxart, hasScreenshot = screenshot, hasBackground = background,
    )

    // Même règle que ApiClient.mediaUrl : rien pour un média que le jeu n'a pas.
    private val mediaUrl: MediaUrl = { game, type, size ->
        val has = when (type) {
            "boxart" -> game.hasBoxart
            "background" -> game.hasBackground
            else -> type in game.screenshotTypes
        }
        if (has) "$type${size?.let { "@$it" }.orEmpty()}" else null
    }

    @Test
    fun `image de fond en grand, sinon capture, sinon jaquette`() {
        assertEquals("background", mediaUrl.backdrop(game(boxart = true, screenshot = true, background = true)))
        assertEquals("screenshot@medium", mediaUrl.backdrop(game(boxart = true, screenshot = true)))
        assertEquals("boxart@medium", mediaUrl.backdrop(game(boxart = true)))
        assertNull(mediaUrl.backdrop(game()))
    }
}
