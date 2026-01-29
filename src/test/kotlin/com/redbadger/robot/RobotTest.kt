package com.redbadger.robot

import com.redbadger.com.redbadger.planet.Mars
import com.redbadger.com.redbadger.robot.Robot
import io.mockk.Runs
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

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

    @Test
    fun `Turning Right Should change the orientation 90 degrees to the right`() {
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val robot = Robot(mars, Pair(1,1), Robot.Orientation.NORTH)
        assertEquals(Robot.Orientation.NORTH, robot.orientation)
        robot.turnRight()
        assertEquals(Robot.Orientation.EAST, robot.orientation)
        robot.turnRight()
        assertEquals(Robot.Orientation.SOUTH, robot.orientation)
        robot.turnRight()
        assertEquals(Robot.Orientation.WEST, robot.orientation)
        robot.turnRight()
        assertEquals(Robot.Orientation.NORTH, robot.orientation)
        robot.turnRight()
        assertEquals(Robot.Orientation.EAST, robot.orientation)
    }

    @Test
    fun `Turning Right Should change the orientation 90 degrees to the left`() {
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val robot = Robot(mars, Pair(1,1), Robot.Orientation.NORTH)
        assertEquals(Robot.Orientation.NORTH, robot.orientation)
        robot.turnLeft()
        assertEquals(Robot.Orientation.WEST, robot.orientation)
        robot.turnLeft()
        assertEquals(Robot.Orientation.SOUTH, robot.orientation)
        robot.turnLeft()
        assertEquals(Robot.Orientation.EAST, robot.orientation)
        robot.turnLeft()
        assertEquals(Robot.Orientation.NORTH, robot.orientation)
        robot.turnLeft()
        assertEquals(Robot.Orientation.WEST, robot.orientation)
    }

    @Test
    fun `Move Forward When Facing North Should increase the y coordinate`() {
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.NORTH)
        unit.moveForward()
        assertEquals(Robot.Orientation.NORTH, unit.orientation)
        assertEquals(Pair(1,2), unit.location)
    }

    @Test
    fun `Move Forward When Facing East Should increase the x coordinate`() {
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.EAST)
        unit.moveForward()
        assertEquals(Robot.Orientation.EAST, unit.orientation)
        assertEquals(Pair(2,1), unit.location)
    }

    @Test
    fun `Move Forward When Facing South Should decrease the y coordinate`() {
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.SOUTH)
        unit.moveForward()
        assertEquals(Robot.Orientation.SOUTH, unit.orientation)
        assertEquals(Pair(1,0), unit.location)
    }

    @Test
    fun `Move Forward When Facing West Should decrease the x coordinate`() {
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.WEST)
        unit.moveForward()
        assertEquals(Robot.Orientation.WEST, unit.orientation)
        assertEquals(Pair(0,1), unit.location)
    }

    @Test
    fun `Robot should report its location in the format X Y Orientation`(){
        val mars = mockk<Mars>()
        every { mars.isWithinBounds(any() ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.WEST)
        assertEquals("1 1 W", unit.toString())
    }

    @Test
    fun `Robots that move outside of the bounds of the grid should be marked as lost`()  {
        val mars = mockk<Mars>()
        val location = Pair(1,1)
        every { mars.isWithinBounds(location ) } returns true
        every { mars.hasScent(any(), any() ) } returns false
        every { mars.leaveScent(any(), any()) } just Runs
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.NORTH)
        val newLocation = Pair(1,2)
        every { mars.isWithinBounds(newLocation) } returns false
        unit.moveForward()
        assertTrue(unit.isLost)
    }

    @Test
    fun `Robots moving outside of the bounds of the grid should leave a sent indicating the direction that is out of bounds`()  {
        val mars = mockk<Mars>()
        every { mars.leaveScent(any(), any()) } just Runs
        every { mars.hasScent(any(), any() ) } returns false
        val location = Pair(1,1)
        every { mars.isWithinBounds(location ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.NORTH)
        val newLocation = Pair(1,2)
        every { mars.isWithinBounds(newLocation) } returns false
        unit.moveForward()
        verify { mars.leaveScent(location, Robot.Orientation.NORTH) }
    }

    @Test
    fun `Robots should not move in a direction that contains a scent`()  {
        val mars = mockk<Mars>()
        every { mars.leaveScent(any(), any()) } just Runs
        every { mars.hasScent(any(), any() ) } returns true
        val location = Pair(1,1)
        every { mars.isWithinBounds(location ) } returns true
        val unit = Robot(mars, Pair(1,1), Robot.Orientation.NORTH)
        val newLocation = Pair(1,2)
        every { mars.isWithinBounds(newLocation) } returns false

        unit.moveForward()

        assertEquals(location, unit.location)
    }
}