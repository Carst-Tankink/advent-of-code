package y2026.day8

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class WordPassTest {
    val sample = WordPass("/y2026/day8/sample")

    @Test
    fun sampleStar1() {
        assertEquals("dceacbed", sample.star1())
    }

    @Test
    fun sampleStar2() {
        assertEquals("edebcaac", sample.star2())
    }
}