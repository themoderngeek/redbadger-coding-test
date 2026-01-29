package com.redbadger.planet

import com.redbadger.com.redbadger.planet.Mars
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals

class MarsTests {

    @Test
    fun `Creating a new instance of Mars should generate a grid of the height and width provided`() {
        val mars = Mars(5, 3)
        assertEquals(5, mars.grid.size)
        assertEquals(3, mars.grid[0].size)
    }

    @Test
    fun `Width and Height of Mars should be between 0 and 50`() {
        assertThrows<IllegalArgumentException> { Mars(51, 3) }
        assertThrows<IllegalArgumentException> { Mars(5, 51) }
        assertThrows<IllegalArgumentException> { Mars(-1, 3) }
        assertThrows<IllegalArgumentException> { Mars(5, -1) }
    }
}