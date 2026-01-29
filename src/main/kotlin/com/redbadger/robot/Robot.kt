package com.redbadger.com.redbadger.robot

import com.redbadger.com.redbadger.planet.Mars


class Robot(planet: Mars, val location: Pair<Int, Int>, var orientation: Orientation) {

    init {
        if (!planet.isWithinBounds(location)) {
            throw IllegalArgumentException("Invalid Landing Location")
        }
    }

    enum class Orientation {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        fun turnRight(): Orientation {
            val nextIndex = (this.ordinal + 1) % Orientation.entries.size
            return Orientation.entries[nextIndex]
        }

    }

    fun turnRight() {
        orientation = orientation.turnRight()
    }

}