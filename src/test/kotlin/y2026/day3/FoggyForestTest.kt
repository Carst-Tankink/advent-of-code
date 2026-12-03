package y2026.day3

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class FoggyForestTest {

    @Test
    fun simpleSamples() {
        (1..4).forEach {1
            val size1 = "/y2026/day3/size1/sample$it"
            assertEquals(1, FoggyForest(size1).star1())

            val size2 = "/y2026/day3/size2/sample$it"
            assertEquals(2, FoggyForest(size2).star1())
        }

        assertEquals(5, FoggyForest("/y2026/day3/size5").star1())

        assertEquals(30, FoggyForest("/y2026/day3/size30").star1())
    }
}