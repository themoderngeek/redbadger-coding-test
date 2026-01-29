package com.redbadger.com.redbadger.robot

class Command {

    interface Command {
        fun execute(robot: Robot)
    }

    class TurnLeftCommand : Command {
        override fun execute(robot: Robot) = robot.turnLeft()
    }

    class TurnRightCommand : Command {
        override fun execute(robot: Robot) = robot.turnRight()
    }

    class MoveForwardCommand : Command {
        override fun execute(robot: Robot) = robot.moveForward()
    }

    object CommandParser {
        private val commandMap = mapOf(
            'L' to TurnLeftCommand(),
            'R' to TurnRightCommand(),
            'F' to MoveForwardCommand()
        )

        fun parse(instructionString: String): List<Command> {
            return instructionString.mapNotNull { commandMap[it] }
        }
    }
}
