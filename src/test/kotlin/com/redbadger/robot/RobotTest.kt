package com.redbadger.robot

import com.redbadger.com.redbadger.planet.Mars
import com.redbadger.com.redbadger.robot.Robot
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals

class RobotTest {

    @Test
    fun `Creating a new Instance sets the initial location and orientation`() {
        val mars = mockk<Mars>()
        val location = Pair(1,1)
        every { mars.isWithinBounds(location ) } returns true
        val unit = Robot(mars, location, Robot.Orientation.EAST)
        assertEquals(Pair(1,1), unit.location)
        assertEquals(Robot.Orientation.EAST, unit.orientation)
    }

    @Test
    fun `Creating a new instance in an invalid location should throw exception`() {
        val mars = mockk<Mars>()
        val location = Pair(10,10)
        every { mars.isWithinBounds(location) } returns false
        assertThrows<IllegalArgumentException> { Robot(mars, location, Robot.Orientation.EAST) }
    }
}