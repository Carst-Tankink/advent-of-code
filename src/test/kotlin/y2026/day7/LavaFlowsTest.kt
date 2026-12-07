package y2026.day7

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import util.Point

class LavaFlowsTest {

    @Test
    fun sample1star1() {
        val sample1 = LavaFlows("/y2026/day7/sample1")
        assertEquals(Point(10185, 13797), sample1.star1())
    }
}