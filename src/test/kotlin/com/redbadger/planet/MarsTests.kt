package com.redbadger.planet

import com.redbadger.com.redbadger.planet.Mars
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class MarsTests {

    @Test
    fun `Creating a new instance of Mars should generate a grid of the height and width provided`() {
        val mars = Mars(5, 3)
        assertEquals(6, mars.grid.size)
        assertEquals(4, mars.grid[0].size)
    }

    @Test
    fun `Width and Height of Mars should be between 0 and 50`() {
        assertThrows<IllegalArgumentException> { Mars(51, 3) }
        assertThrows<IllegalArgumentException> { Mars(5, 51) }
        assertThrows<IllegalArgumentException> { Mars(-1, 3) }
        assertThrows<IllegalArgumentException> { Mars(5, -1) }
    }

    @Test
    fun `Coordinates within the grid should return true when checking if inbounds`() {
        val mars = Mars(5, 3)
        assert(mars.isWithinBounds(Pair(1,1)))
    }

    @Test
    fun `Coordinates out of the height of the grid should return false when checking if inbounds`() {
        val mars = Mars(5, 3)
        assertFalse(mars.isWithinBounds(Pair(10,1)))
    }

    @Test
    fun `Coordinates out of the width of the grid should return false when checking if inbounds`() {
        val mars = Mars(5, 3)
        assertFalse(mars.isWithinBounds(Pair(1,10)))
    }
}
