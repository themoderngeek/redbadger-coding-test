package com.redbadger.com.redbadger.robot

import com.redbadger.com.redbadger.planet.Mars


class Robot(planet: Mars,  val location: Pair<Int, Int>, val orientation: Orientation) {


    enum class Orientation {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }

}