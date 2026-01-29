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

        //Expected Output 1 1 E
        assertEquals("1 1 EAST", robot.toString())

    }
}