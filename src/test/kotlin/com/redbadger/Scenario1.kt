package com.redbadger

import com.redbadger.com.redbadger.planet.Mars
import com.redbadger.com.redbadger.robot.Robot
import kotlin.test.Test
import kotlin.test.assertEquals

class Scenario1 {

    /**
     * 5 3
     * 1 1 E
     * RFRFRFRF
     * 3 2 N
     * FRRFLLFFRRFLL
     * 0 3 W
     * LLFFFLFLFL
     *
     * 1 1 E
     *
     * 3 3 N LOST
     *
     * 2 3 S
     */
    @Test
    fun `Scenario 1 from Requirements`() {

        //Initialise the world
        val mars = Mars(5, 3)

        //Land a robot on Mars

        val robot = Robot(mars, Pair(1,1), Robot.Orientation.EAST)

        //R
        robot.turnRight()
        //F
        robot.moveForward()
        //R
        robot.turnRight()
        //F
        robot.moveForward()
        //R
        robot.turnRight()
        //F
        robot.moveForward()
        //R
        robot.turnRight()
        //F
        robot.moveForward()

        assertEquals("1 1 E", robot.toString())

        val robot2 = Robot(mars, Pair(3,2), Robot.Orientation.NORTH)

        robot2.moveForward()
        robot2.turnRight()
        robot2.turnRight()
        robot2.moveForward()
        robot2.turnLeft()
        robot2.turnLeft()
        robot2.moveForward()
        robot2.moveForward()
        robot2.turnRight()
        robot2.turnRight()
        robot2.moveForward()
        robot2.turnLeft()
        robot2.turnLeft()
        assertEquals("3 3 N LOST", robot2.toString())

        val robot3 = Robot(mars, Pair(0,3), Robot.Orientation.WEST)

        robot3.turnLeft()
        robot3.turnLeft()
        robot3.moveForward()
        robot3.moveForward()
        robot3.moveForward()
        robot3.turnLeft()
        robot3.moveForward()
        robot3.turnLeft()
        robot3.moveForward()
        robot3.turnLeft()

        assertEquals("2 3 S", robot3.toString())

    }
}
