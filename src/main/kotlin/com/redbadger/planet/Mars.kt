package com.redbadger.com.redbadger.planet

class Mars(height: Int, width: Int) {

    init {
        require(height in 0 ..50) {
            "Height must be between 0 and 50"
        }
        require(width in 0 ..50) {
            "Width must be between 0 and 50"
        }
    }

    val grid = Array(height) { Array(width) { 0 } }

}