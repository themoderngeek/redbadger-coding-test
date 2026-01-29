package com.redbadger.com.redbadger.planet

import com.redbadger.com.redbadger.robot.Robot

class Mars(val height: Int, val width: Int) {

    init {
        require(height in 0 ..50) {
            "Height must be between 0 and 50"
        }
        require(width in 0 ..50) {
            "Width must be between 0 and 50"
        }
    }

    val grid = Array(height + 1) { Array(width + 1) { BooleanArray(4) } }

    fun leaveScent(location: Pair<Int, Int>, orientation: Robot.Orientation) {
        if (isWithinBounds(location)) {
            grid[location.first][location.second][orientation.ordinal] = true
        }
    }

    fun hasScent(location: Pair<Int, Int>, orientation: Robot.Orientation): Boolean {
        return grid[location.first][location.second][orientation.ordinal]
    }

    fun isWithinBounds(location: Pair<Int, Int>): Boolean {
        return location.first in 0..height && location.second in 0..width
    }

}
