package com.redbadger.com.redbadger.planet

class Mars(val height: Int, val width: Int) {

    init {
        require(height in 0 ..50) {
            "Height must be between 0 and 50"
        }
        require(width in 0 ..50) {
            "Width must be between 0 and 50"
        }
    }

    val grid = Array(height) { Array(width) { 0 } }


    fun isWithinBounds(location: Pair<Int, Int>): Boolean {
        return location.first in 0..height && location.second in 0..width
    }

}