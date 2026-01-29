package com.redbadger.robot

import com.redbadger.com.redbadger.planet.Mars
import com.redbadger.com.redbadger.robot.Robot
import io.mockk.mockk
import kotlin.test.Test
import kotlin.test.assertEquals

class RobotTest {

    @Test
    fun `Creating a new Instance sets the initial location`() {
        val mars = mockk<Mars>()
        val unit = Robot(mars, Pair(1,1))
        assertEquals(Pair(1,1), unit.location)
    }
}