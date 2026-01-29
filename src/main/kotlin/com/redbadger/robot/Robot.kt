package com.redbadger.com.redbadger.robot

import com.redbadger.com.redbadger.planet.Mars


class Robot(var planet: Mars, var location: Pair<Int, Int>, var orientation: Orientation) {

    var isLost: Boolean = false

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

        fun turnLeft(): Orientation {
            val nextIndex = (this.ordinal + 3) % Orientation.entries.size
            return Orientation.entries[nextIndex]
        }

    }

    fun turnRight() {
        orientation = orientation.turnRight()
    }

    fun turnLeft() {
        orientation = orientation.turnLeft()
    }

    fun moveForward() {
        if (isLost) return

        val newLocation = when (this.orientation) {
            Orientation.NORTH -> {
                Pair(location.first, location.second + 1)
            }

            Orientation.EAST -> {
                Pair(location.first + 1, location.second)
            }

            Orientation.SOUTH -> {
                Pair(location.first, location.second - 1)
            }

            Orientation.WEST -> {
                Pair(location.first - 1, location.second)
            }
        }

        if (planet.isWithinBounds(newLocation)) {
            location = newLocation
        } else {
            if(planet.hasScent(location, orientation)) {
                return
            } else
                isLost = true
                planet.leaveScent(location, orientation)
        }
    }

    override fun toString(): String {
        return StringBuilder()
            .append(location.first)
            .append(" ")
            .append(location.second)
            .append(" ")
            .append(orientation.toString()[0])
            .append(if (isLost) " LOST" else "")
            .toString()
    }

}