package com.example.spidersolitaire

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SpiderGameEngineTest {

    @Test
    fun `newGame deals 10 columns and 54 cards in tableau`() {
        val state = SpiderGameEngine(seed = 1).newGame()

        assertEquals(10, state.tableau.size)
        assertEquals(54, state.tableau.flatten().size)
        assertEquals(5, state.stockDealsLeft)
    }

    @Test
    fun `only top card is face up in every column`() {
        val state = SpiderGameEngine(seed = 7).newGame()

        state.tableau.forEach { column ->
            assertTrue(column.dropLast(1).all { !it.faceUp })
            assertTrue(column.last().faceUp)
        }
    }
}
