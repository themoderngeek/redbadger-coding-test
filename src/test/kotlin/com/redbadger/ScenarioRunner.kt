package com.redbadger

import com.redbadger.com.redbadger.planet.Mars
import com.redbadger.com.redbadger.robot.Command
import com.redbadger.com.redbadger.robot.Robot
import java.util.Scanner
import kotlin.test.Test

class ScenarioRunner {

    @Test
    fun `run scenario`() {
        val scanner = Scanner(this.javaClass.classLoader.getResource("Scenario1").openStream())

        if (!scanner.hasNextInt()) return
        val width = scanner.nextInt()
        val height = scanner.nextInt()

        val planet = Mars(width, height)

        while (scanner.hasNext()) {
            if (!scanner.hasNextInt()) break
            val x = scanner.nextInt()
            val y = scanner.nextInt()
            val orientationStr = scanner.next()
            val orientation = Robot.Orientation.fromCode(orientationStr)

            val robot = Robot(planet, Pair(x, y), orientation)

            if (scanner.hasNext()) {
                val instructionString = scanner.next()
                val commands = Command.CommandParser.parse(instructionString)

                for (command in commands) {
                    command.execute(robot)
                    if (robot.isLost) break
                }
            }

            println(robot)
        }
    }
}
