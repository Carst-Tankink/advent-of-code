package y2026.day5

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RhythmicFactoryTest {

    val sample = RhythmicFactory("/y2026/day5/sample")

    @Test
    fun sample1star1() {
        assertEquals(4268, sample.star1())
    }
}